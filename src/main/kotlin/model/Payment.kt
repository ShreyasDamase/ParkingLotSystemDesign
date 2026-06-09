package com.parkinglot.model

import com.parkinglot.enums.PaymentStatus
import java.time.LocalDateTime

data class Payment(
    val id: Int,
    val amount: Double,
    val status: Enum<PaymentStatus>,
    val timeStamp: LocalDateTime = LocalDateTime.now()
)
