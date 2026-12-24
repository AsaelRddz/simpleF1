package com.arddz.simplef1.data.mapper

import com.arddz.simplef1.data.remote.dto.SessionDto
import com.arddz.simplef1.domain.model.Session


internal fun SessionDto.toSession(): Session {
    return Session(
        session = sessionName,
        circuit = circuitShortName,
        location = location,
        date = dateStart,
    )
}