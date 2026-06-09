package com.parkinglot.model

import com.parkinglot.enums.GateType

data class Gate(
    val id: Int,
    val parkingLotId: String,
    val type: Enum<GateType>
)