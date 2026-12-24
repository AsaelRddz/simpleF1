package com.arddz.simplef1.domain.model

data class Session(

    // session_name
    val session : String,

    // circuit_short_name -> Circuit of Baku
    val circuit : String,

    // location -> "Spielbierg" - Austria Grand Prix
    val location: String,

    // date_start
    val date : String,
)
