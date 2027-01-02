package com.arddz.simplef1.data.remote

import com.arddz.simplef1.data.remote.dto.DriverResultDto
import com.arddz.simplef1.data.remote.dto.SessionDto
import com.arddz.simplef1.data.remote.dto.SessionResultDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("v1/sessions")
    suspend fun getSessions(
        @Query("session_name") sessionName: String? = "Race",
        @Query("session_key") sessionKey: String? = null,
        @Query("year") year: Int? = null,
    ): List<SessionDto>

    @GET("v1/session_result")
    suspend fun getResultSession(@Query("session_key") sessionKey: String = "latest"): List<SessionResultDto>

    @GET("v1/drivers")
    suspend fun getResultDriver(@Query("session_key") sessionKey: String = "latest"): List<DriverResultDto>
}