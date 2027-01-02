package com.arddz.simplef1.data.repository

import com.arddz.simplef1.data.mapper.mergeToSessionResults
import com.arddz.simplef1.data.mapper.toCancelledSessionResult
import com.arddz.simplef1.data.remote.ApiService
import com.arddz.simplef1.data.remote.dto.SessionDto
import com.arddz.simplef1.domain.model.SessionResult
import com.arddz.simplef1.domain.repository.SessionRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import java.time.Instant
import java.time.OffsetDateTime
import javax.inject.Inject

class SessionRepositoryImpl(
    private val apiService: ApiService,
    private val nowProvider: () -> Instant,
) : SessionRepository {

    @Inject
    constructor(apiService: ApiService) : this(
        apiService = apiService,
        nowProvider = { Instant.now() },
    )

    // OpenF1 includes future seasons (e.g. next year), so ignore races that have not started yet.
    private fun findLatestStartedRace(races: List<SessionDto>, now: Instant): SessionDto? =
        races
            .mapNotNull { session ->
                val startInstant = runCatching {
                    OffsetDateTime.parse(session.dateStart).toInstant()
                }.getOrNull() ?: return@mapNotNull null
                session to startInstant
            }
            .filter { (_, startInstant) -> !startInstant.isAfter(now) }
            .maxByOrNull { (_, startInstant) -> startInstant }
            ?.first

    override suspend fun getSessions(): List<SessionResult> = coroutineScope {
        val now = nowProvider()
        // Query all races without session_key=latest so we still find the last Race
        // even when the most recent global session is Practice or Qualifying.
        val races = apiService.getSessions(sessionName = "Race", sessionKey = null)

        val latestRace = findLatestStartedRace(races, now)
            ?: return@coroutineScope emptyList()

        // Preserve cancelled races for the UI without calling results/drivers endpoints.
        if (latestRace.isCancelled) {
            return@coroutineScope listOf(latestRace.toCancelledSessionResult())
        }

        // Pin both calls to the same sessionKey and run them in parallel.
        val sessionKey = latestRace.sessionKey.toString()
        val resultsDeferred = async { apiService.getResultSession(sessionKey) }
        val driversDeferred = async { apiService.getResultDriver(sessionKey) }

        val results = resultsDeferred.await()
        val drivers = driversDeferred.await()

        mergeToSessionResults(
            sessions = listOf(latestRace),
            results = results,
            drivers = drivers,
        )
    }
}
