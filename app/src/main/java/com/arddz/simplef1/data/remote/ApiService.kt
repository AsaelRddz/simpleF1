package com.arddz.simplef1.data.remote

import com.arddz.simplef1.data.remote.dto.SessionDto
import retrofit2.http.GET

interface ApiService {
    @GET("v1/sessions?session_name=Race")
    suspend fun getSessions() : List<SessionDto>
}