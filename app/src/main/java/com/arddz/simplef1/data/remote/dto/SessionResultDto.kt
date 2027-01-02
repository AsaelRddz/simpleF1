package com.arddz.simplef1.data.remote.dto

import com.google.gson.annotations.SerializedName

data class SessionResultDto(
    @SerializedName("position")
    val position: Int?,
    @SerializedName("driver_number")
    val driverNumber: Int,
    @SerializedName("number_of_laps")
    val numberOfLaps: Int,
    @SerializedName("points")
    val points: Double? = null,
    @SerializedName("dnf")
    val dnf: Boolean,
    @SerializedName("dns")
    val dns: Boolean,
    @SerializedName("dsq")
    val dsq: Boolean,
    @SerializedName("duration")
    val duration: Double?,
    @SerializedName("gap_to_leader")
    val gapToLeader: String?,
    @SerializedName("meeting_key")
    val meetingKey: Int,
    @SerializedName("session_key")
    val sessionKey: Int,
)
