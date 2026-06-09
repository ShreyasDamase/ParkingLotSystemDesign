package com.parkinglot.model

import java.time.LocalDateTime

data class Ticket(
    val id: Int,
    val inTime: LocalDateTime,
    val outTime: LocalDateTime? = null,
    val vehicleId: Int,
    val paymentId: Int? = null,
    val parkingSlotId: Int,
)