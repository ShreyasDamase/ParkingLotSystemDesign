package com.parkinglot.model

import java.time.LocalDateTime

data class Ticket(
    val id: Int? = null,
    val inTime: LocalDateTime,
    var outTime: LocalDateTime? = null,
    val vehicleId: Int,
    var paymentId: Int? = null,
    val parkingSlotId: Int,
)