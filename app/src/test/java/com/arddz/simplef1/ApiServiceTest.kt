package com.arddz.simplef1

import com.arddz.simplef1.di.NetworkModule
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test

/** Integration test against the live OpenF1 API; requires internet access. */
class ApiServiceTest {

    @Test(timeout = 60_000)
    fun getSessions_returnsRaces() = runBlocking {
        val retrofit = NetworkModule.provideRetrofit()
        val api = NetworkModule.provideApiService(retrofit)

        val sessions = api.getSessions()

        assertTrue("The API returned an empty list", sessions.isNotEmpty())
        assertTrue(
            "The API returned sessions that are not races",
            sessions.all { it.sessionName == "Race" },
        )

        println("OpenF1 returned ${sessions.size} races")
        sessions.take(5).forEach {
            println("${it.year} - ${it.countryName}: ${it.sessionName}")
        }
    }

    @Test(timeout = 60_000)
    fun getResultSessions_returnsResultsForSession() = runBlocking {
        val retrofit = NetworkModule.provideRetrofit()
        val api = NetworkModule.provideApiService(retrofit)

        val sessionKey = 7782
        val results = api.getResultSession(sessionKey)

        assertTrue("The API returned an empty list", results.isNotEmpty())
        assertTrue(
            "The API returned results for a different session",
            results.all { it.sessionKey == sessionKey },
        )

        println("OpenF1 returned ${results.size} session results")
        results.take(5).forEach {
            println("P${it.position} - #${it.driverNumber}: ${it.duration}s (gap: ${it.gapToLeader}s)")
        }
    }

    @Test(timeout = 60_000)
    fun getResultDriver_returnsDriversForSession() = runBlocking {
        val retrofit = NetworkModule.provideRetrofit()
        val api = NetworkModule.provideApiService(retrofit)

        val sessionKey = 7782
        val drivers = api.getResultDriver(sessionKey)

        assertTrue("The API returned an empty list", drivers.isNotEmpty())
        assertTrue(
            "The API returned drivers for a different session",
            drivers.all { it.sessionKey == sessionKey },
        )

        println("OpenF1 returned ${drivers.size} drivers")
        drivers.take(5).forEach {
            println("#${it.driverNumber} ${it.nameAcronym} - ${it.fullName} (${it.teamName})")
        }
    }
}
