package com.arddz.simplef1.data.mapper

import com.arddz.simplef1.data.remote.dto.DriverResultDto
import com.arddz.simplef1.data.remote.dto.SessionDto
import com.arddz.simplef1.data.remote.dto.SessionResultDto
import com.arddz.simplef1.domain.model.LocationSession
import com.arddz.simplef1.domain.model.SessionResult
import com.arddz.simplef1.domain.model.SessionResultStatus

internal fun mergeToSessionResults(
    sessions: List<SessionDto>,
    results: List<SessionResultDto>,
    drivers: List<DriverResultDto>,
): List<SessionResult> {
    val sessionsByKey = sessions.associateBy { it.sessionKey }
    val driversByNumber = drivers.associateBy { it.driverNumber }

    return results
        .sortedWith(compareBy(nullsLast()) { it.position })
        .mapNotNull { result ->
            val session = sessionsByKey[result.sessionKey] ?: return@mapNotNull null
            val driver = driversByNumber[result.driverNumber] ?: return@mapNotNull null

            SessionResult(
                session = session.sessionName,
                circuit = session.circuitShortName,
                location = session.toGrandPrix().displayName,
                date = session.dateStart,
                isCancelled = session.isCancelled,
                position = result.position,
                status = result.toStatus(),
                gapToLeader = result.gapToLeader,
                points = result.points,
                driverNumber = driver.driverNumber,
                driverName = driver.broadcastName,
                driverImage = driver.headshotUrl.orEmpty(),
                teamName = driver.teamName,
                teamColor = driver.teamColour.normalizeHexColor(),
            )
        }
}

internal fun SessionDto.toCancelledSessionResult(): SessionResult = SessionResult(
    session = sessionName,
    circuit = circuitShortName,
    location = location,
    date = dateStart,
    isCancelled = true,
    position = null,
    status = null,
    gapToLeader = null,
    points = null,
    driverNumber = 0,
    driverName = "",
    driverImage = "",
    teamName = "",
    teamColor = "",
)

private fun SessionResultDto.toStatus(): SessionResultStatus = when {
    dsq -> SessionResultStatus.DSQ
    dns -> SessionResultStatus.DNS
    dnf -> SessionResultStatus.DNF
    else -> SessionResultStatus.FINISHED
}

internal fun SessionDto.toGrandPrix(): LocationSession = when (location.lowercase()) {
    "sakhir", "bahrain", "sepang", "kuala lumpur" -> LocationSession.BAHRAIN
    "jeddah" -> LocationSession.SAUDI_ARABIA
    "melbourne" -> LocationSession.AUSTRALIA
    "shanghai" -> LocationSession.CHINA
    "suzuka" -> LocationSession.JAPAN
    "miami", "miami gardens" -> LocationSession.MIAMI
    "montréal", "montreal" -> LocationSession.CANADA
    "monaco", "monte carlo" -> LocationSession.MONACO
    "barcelona" -> LocationSession.SPAIN_BARCELONA
    "spielberg" -> LocationSession.AUSTRIA
    "silverstone" -> LocationSession.GREAT_BRITAIN
    "spa-francorchamps" -> LocationSession.BELGIUM
    "budapest" -> LocationSession.HUNGARY
    "zandvoort" -> LocationSession.NETHERLANDS
    "monza" -> LocationSession.ITALY
    "madrid" -> LocationSession.SPAIN_MADRID
    "baku" -> LocationSession.AZERBAIJAN
    "singapore", "marina bay" -> LocationSession.SINGAPORE
    "austin" -> LocationSession.UNITED_STATES
    "mexico city" -> LocationSession.MEXICO_CITY
    "são paulo", "sao paulo" -> LocationSession.SAO_PAULO
    "las vegas" -> LocationSession.LAS_VEGAS
    "lusail" -> LocationSession.QATAR
    "yas island", "yas marina", "abu dhabi" -> LocationSession.ABU_DHABI
    "imola" -> LocationSession.IMOLA
    "portimão", "portimao" -> LocationSession.PORTUGAL
    "istanbul" -> LocationSession.TURKEY
    else -> LocationSession.UNITED_STATES
}

private fun String.normalizeHexColor(): String =
    if (isBlank() || startsWith("#")) this else "#$this"