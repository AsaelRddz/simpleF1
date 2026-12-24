package com.arddz.simplef1.domain.repository

import com.arddz.simplef1.domain.model.Session

interface SessionRepository {
    suspend fun getSessions() : List<Session>
}