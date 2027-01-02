package com.arddz.simplef1

import com.arddz.simplef1.data.mapper.toGrandPrix
import com.arddz.simplef1.data.repository.SessionRepositoryImpl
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
        val results = api.getResultSession(sessionKey.toString())

        assertTrue("The API returned an empty list", results.isNotEmpty())
        assertTrue(
            "The API returned results for a different session",
            results.all { it.sessionKey == sessionKey },
        )

        println("OpenF1 returned ${results.size} session results")
        results.take(5).forEach {
            println("P${it.position} - #${it.driverNumber}: ${it.duration}s (gap: ${it.gapToLeader})")
        }
    }

    @Test(timeout = 60_000)
    fun getResultDriver_returnsDriversForSession() = runBlocking {
        val retrofit = NetworkModule.provideRetrofit()
        val api = NetworkModule.provideApiService(retrofit)

        val sessionKey = 7782
        val drivers = api.getResultDriver(sessionKey.toString())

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

    @Test(timeout = 60_000)
    fun getMergedSessionResults_returnsOrderedResults() = runBlocking {
        val retrofit = NetworkModule.provideRetrofit()
        val api = NetworkModule.provideApiService(retrofit)
        val repository = SessionRepositoryImpl(api)

        val results = repository.getSessions()

        assertTrue("The repository returned an empty list", results.isNotEmpty())
        val classified = results.takeWhile { it.position != null }
        val unclassified = results.drop(classified.size)
        assertTrue(
            "Classified results are not sorted by position",
            classified.zipWithNext().all { (current, next) ->
                (current.position ?: Int.MAX_VALUE) <= (next.position ?: Int.MAX_VALUE)
            },
        )
        assertTrue(
            "Unclassified results (position null) should be at the end of the list",
            unclassified.all { it.position == null },
        )
        assertTrue(
            "Some merged results are missing session or driver fields",
            results.all {
                it.session.isNotBlank() &&
                    it.circuit.isNotBlank() &&
                    it.driverName.isNotBlank() &&
                    it.teamName.isNotBlank() &&
                    it.teamColor.startsWith("#")
            },
        )

        println("Merged ${results.size} session results")
        results.take(5).forEach {
            println("P${it.position ?: it.status} - #${it.driverNumber} ${it.driverName} (${it.teamName}, ${it.teamColor}) | ${it.circuit} - ${it.session}")
        }
    }

    @Test(timeout = 60_000)
    fun getSessions_mapsLocationsToGrandPrix() = runBlocking {
        val retrofit = NetworkModule.provideRetrofit()
        val api = NetworkModule.provideApiService(retrofit)

        val sessions = api.getSessions()

        assertTrue("The API returned an empty list", sessions.isNotEmpty())
        val uniqueByLocation = sessions.distinctBy { it.location.lowercase() }
        assertTrue(
            "Some sessions mapped to a blank Grand Prix name",
            uniqueByLocation.all { it.toGrandPrix().displayName.isNotBlank() },
        )

        println("Mapped ${uniqueByLocation.size} unique OpenF1 locations")
        uniqueByLocation.forEach {
            val grandPrix = it.toGrandPrix()
            println("${it.location} (${it.countryName}) -> $grandPrix (${grandPrix.displayName})")
        }
    }
}
