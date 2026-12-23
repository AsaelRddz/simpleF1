package com.arddz.simplef1.data.dto

data class SessionDto(
    val session_key: Int,
    val session_type: String,
    val session_name: String,
    val date_start: String,
    val date_end: String,
    val meeting_key: Int,
    val circuit_key: Int,
    val circuit_short_name: String,
    val country_key: Int,
    val country_code: String,
    val country_name: String,
    val location: String,
    val gmt_offset: String,
    val year: Int,
    val is_cancelled: Boolean,
)
