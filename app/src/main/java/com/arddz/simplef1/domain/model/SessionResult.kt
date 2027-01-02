package com.arddz.simplef1.domain.model

data class SessionResult(

    // session
    /** session_name **/
    val session: String,

    /** circuit_short_name -> Circuit of Baku **/
    val circuit: String,

    /** location -> "Spielbierg" - Austria Grand Prix **/
    val location: String,

    /** date_start **/
    val date: String,

    /** is_cancelled **/
    val isCancelled: Boolean,

    // session result

    val position: Int?,

    val status: SessionResultStatus?,

    val gapToLeader: String?,

    val points: Double?,

    // driver

    val driverNumber: Int,

    /** broadcast_name **/
    val driverName: String,

    val driverImage: String,

    val teamName: String,

    val teamColor: String,
)

enum class SessionResultStatus {
    FINISHED,
    DNF,
    DNS,
    DSQ,
}

enum class LocationSession(val displayName: String) {
    BAHRAIN("Bahrain Grand Prix"),
    SAUDI_ARABIA("Saudi Arabian Grand Prix"),
    AUSTRALIA("Australian Grand Prix"),
    CHINA("Chinese Grand Prix"),
    JAPAN("Japanese Grand Prix"),
    MIAMI("Miami Grand Prix"),
    CANADA("Canadian Grand Prix"),
    MONACO("Monaco Grand Prix"),
    SPAIN_BARCELONA("Barcelona Grand Prix"),
    AUSTRIA("Austrian Grand Prix"),
    GREAT_BRITAIN("British Grand Prix"),
    BELGIUM("Belgian Grand Prix"),
    HUNGARY("Hungarian Grand Prix"),
    NETHERLANDS("Dutch Grand Prix"),
    ITALY("Italian Grand Prix"),
    SPAIN_MADRID("Spanish Grand Prix"),
    AZERBAIJAN("Azerbaijan Grand Prix"),
    SINGAPORE("Singapore Grand Prix"),
    UNITED_STATES("United States Grand Prix"),
    MEXICO_CITY("Mexico City Grand Prix"),
    SAO_PAULO("São Paulo Grand Prix"),
    LAS_VEGAS("Las Vegas Grand Prix"),
    QATAR("Qatar Grand Prix"),
    ABU_DHABI("Abu Dhabi Grand Prix"),
    PORTUGAL("Portuguese Grand Prix"),
    TURKEY("Turkish Grand Prix"),
    IMOLA("Emilia Romagna Grand Prix"),
}