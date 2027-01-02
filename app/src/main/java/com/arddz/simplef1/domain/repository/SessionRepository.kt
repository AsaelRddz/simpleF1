package com.arddz.simplef1.domain.repository

import com.arddz.simplef1.domain.model.SessionResult

interface SessionRepository {
    suspend fun getSessions() : List<SessionResult>
}