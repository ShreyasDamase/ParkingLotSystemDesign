package com.parkinglot.repository

import com.parkinglot.enums.PaymentStatus
import com.parkinglot.model.Payment
import java.time.Duration
import java.time.LocalDateTime

class PaymentRepository {
    private var count: Int = 0
    private val oneMinuteCharge = 0.5
    fun generatePaymentId(): Int {
        count += 1
        return count
    }

    fun generatepayment(inTime: LocalDateTime, status: PaymentStatus): Payment? {
        if (status == PaymentStatus.SUCESSED) {

            return Payment(
                id = generatePaymentId(),
                amount = getAmmount(inTime),
                status = status
            )
        }
        return null
    }

    private fun getAmmount(inTime: LocalDateTime): Double {
        val outTime = LocalDateTime.now()
        val duration = Duration.between(inTime, outTime)
        val minute = duration.toMinutes().toInt()
        return minute * oneMinuteCharge


    }
}