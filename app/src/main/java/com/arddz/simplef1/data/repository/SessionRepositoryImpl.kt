package com.arddz.simplef1.data.repository

import android.util.Log
import com.arddz.simplef1.data.mapper.toSession
import com.arddz.simplef1.data.remote.ApiService
import com.arddz.simplef1.domain.model.Session
import com.arddz.simplef1.domain.repository.SessionRepository
import javax.inject.Inject

class SessionRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : SessionRepository {
    override suspend fun getSessions(): List<Session> {
        try {
            val sessions = apiService.getSessions()
            return sessions.map { it.toSession() }
        } catch (exception : Exception) {
            Log.e("session exception", exception.message.toString())
        }
        return arrayListOf()
    }
}
