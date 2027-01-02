package com.arddz.simplef1.data.mapper

import com.arddz.simplef1.data.remote.dto.DriverResultDto
import com.arddz.simplef1.data.remote.dto.SessionDto
import com.arddz.simplef1.data.remote.dto.SessionResultDto
import com.arddz.simplef1.domain.model.SessionResultStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SessionMapperTest {

    @Test
    fun mergeToSessionResults_ordersNullPositionsLastAndMapsFields() {
        val session = createSession(sessionKey = 11436, isCancelled = false)
        val results = listOf(
            createResult(sessionKey = 11436, driverNumber = 5, position = null, dnf = true, duration = null, gap = null, points = 0.0),
            createResult(sessionKey = 11436, driverNumber = 55, position = 14, duration = null, gap = "+1 LAP", points = 0.0),
            createResult(sessionKey = 11436, driverNumber = 3, position = 1, duration = 5256.635, gap = "0", points = 25.0),
            createResult(sessionKey = 11436, driverNumber = 40, position = 2, duration = 5258.307, gap = "1.672", points = 18.0),
        )
        val drivers = listOf(
            createDriver(sessionKey = 11436, driverNumber = 3, name = "D RICCIARDO", teamColor = "3671C6", headshotUrl = "https://example.com/3.png"),
            createDriver(sessionKey = 11436, driverNumber = 40, name = "L LAWSON", teamColor = "#5E8FAA", headshotUrl = null),
            createDriver(sessionKey = 11436, driverNumber = 55, name = "C SAINZ", teamColor = "F91536"),
            createDriver(sessionKey = 11436, driverNumber = 5, name = "G BORTOLETO", teamColor = "00E701"),
        )

        val merged = mergeToSessionResults(listOf(session), results, drivers)

        assertEquals(listOf(1, 2, 14, null), merged.map { it.position })
        assertEquals("Abu Dhabi Grand Prix", merged[0].location)
        assertEquals("#3671C6", merged[0].teamColor)
        assertEquals(25.0, merged[0].points)
        assertEquals(SessionResultStatus.FINISHED, merged[0].status)
        assertEquals("#5E8FAA", merged[1].teamColor)
        assertEquals("", merged[1].driverImage)
        assertEquals("+1 LAP", merged[2].gapToLeader)
        assertEquals(SessionResultStatus.DNF, merged[3].status)
        assertNull(merged[3].gapToLeader)
    }

    @Test
    fun mergeToSessionResults_mapsDnsAndDsqStatuses() {
        val session = createSession(sessionKey = 11436, isCancelled = false)
        val results = listOf(
            createResult(sessionKey = 11436, driverNumber = 1, position = null, dns = true),
            createResult(sessionKey = 11436, driverNumber = 2, position = null, dsq = true),
        )
        val drivers = listOf(
            createDriver(sessionKey = 11436, driverNumber = 1, name = "M VERSTAPPEN"),
            createDriver(sessionKey = 11436, driverNumber = 2, name = "L SARGEANT"),
        )

        val merged = mergeToSessionResults(listOf(session), results, drivers)

        assertEquals(SessionResultStatus.DNS, merged[0].status)
        assertEquals(SessionResultStatus.DSQ, merged[1].status)
    }

    @Test
    fun toCancelledSessionResult_preservesCancelledState() {
        val cancelled = createSession(sessionKey = 11261, isCancelled = true).toCancelledSessionResult()

        assertTrue(cancelled.isCancelled)
        assertNull(cancelled.position)
        assertNull(cancelled.status)
        assertEquals("Race", cancelled.session)
    }

    @Test
    fun mergeToSessionResults_skipsMismatchedSessionOrDriver() {
        val session = createSession(sessionKey = 11436, isCancelled = false)
        val results = listOf(
            createResult(sessionKey = 9999, driverNumber = 1, position = 1),
            createResult(sessionKey = 11436, driverNumber = 99, position = 2),
        )
        val drivers = listOf(createDriver(sessionKey = 11436, driverNumber = 1, name = "M VERSTAPPEN"))

        val merged = mergeToSessionResults(listOf(session), results, drivers)

        assertTrue(merged.isEmpty())
    }

    @Test
    fun mergeToSessionResults_mapsKnownLocationsFromOpenF1() {
        val locationsToExpected = mapOf(
            "Sakhir" to "Bahrain Grand Prix",
            "Bahrain" to "Bahrain Grand Prix",
            "Kuala Lumpur" to "Bahrain Grand Prix",
            "Miami Gardens" to "Miami Grand Prix",
            "Yas Marina" to "Abu Dhabi Grand Prix",
            "Yas Island" to "Abu Dhabi Grand Prix",
            "Imola" to "Emilia Romagna Grand Prix",
            "Montréal" to "Canadian Grand Prix",
            "São Paulo" to "São Paulo Grand Prix",
            "Portimão" to "Portuguese Grand Prix",
        )

        locationsToExpected.entries.forEachIndexed { index, (rawLocation, expectedName) ->
            val sessionKey = 10_000 + index
            val session = createSession(sessionKey = sessionKey, isCancelled = false, location = rawLocation)
            val result = createResult(sessionKey = sessionKey, driverNumber = 1, position = 1)
            val driver = createDriver(sessionKey = sessionKey, driverNumber = 1, name = "M VERSTAPPEN")

            val merged = mergeToSessionResults(listOf(session), listOf(result), listOf(driver))

            assertEquals("Failed mapping for '$rawLocation'", expectedName, merged.single().location)
        }
    }

    private fun createSession(
        sessionKey: Int,
        isCancelled: Boolean,
        location: String = "Yas Marina",
    ) = SessionDto(
        sessionKey = sessionKey,
        sessionType = "Race",
        sessionName = "Race",
        dateStart = "2026-12-06T13:00:00+00:00",
        dateEnd = "2026-12-06T15:00:00+00:00",
        meetingKey = 1302,
        circuitKey = 70,
        circuitShortName = "Yas Marina Circuit",
        countryKey = 21,
        countryCode = "UAE",
        countryName = "United Arab Emirates",
        location = location,
        gmtOffset = "04:00:00",
        year = 2026,
        isCancelled = isCancelled,
    )

    private fun createResult(
        sessionKey: Int,
        driverNumber: Int,
        position: Int?,
        dnf: Boolean = false,
        dns: Boolean = false,
        dsq: Boolean = false,
        duration: Double? = null,
        gap: String? = null,
        points: Double? = null,
    ) = SessionResultDto(
        position = position,
        driverNumber = driverNumber,
        numberOfLaps = 58,
        points = points,
        dnf = dnf,
        dns = dns,
        dsq = dsq,
        duration = duration,
        gapToLeader = gap,
        meetingKey = 1302,
        sessionKey = sessionKey,
    )

    private fun createDriver(
        sessionKey: Int,
        driverNumber: Int,
        name: String,
        teamColor: String = "3671C6",
        headshotUrl: String? = "https://example.com/driver.png",
    ) = DriverResultDto(
        meetingKey = 1302,
        sessionKey = sessionKey,
        driverNumber = driverNumber,
        broadcastName = name,
        fullName = name,
        nameAcronym = "DRV",
        teamName = "Test Team",
        teamColour = teamColor,
        firstName = "First",
        lastName = "Last",
        headshotUrl = headshotUrl,
        countryCode = "NED",
    )
}
