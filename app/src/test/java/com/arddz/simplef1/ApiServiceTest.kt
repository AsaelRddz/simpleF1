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

        assertTrue("La API devolvió una lista vacía", sessions.isNotEmpty())
        assertTrue(
            "La API devolvió sesiones que no son carreras",
            sessions.all { it.sessionName == "Race" },
        )

        println("OpenF1 devolvió ${sessions.size} carreras")
        sessions.take(5).forEach {
            println("${it.year} - ${it.countryName}: ${it.sessionName}")
        }
    }
}
