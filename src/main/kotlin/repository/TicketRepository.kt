package com.parkinglot.repository

import com.parkinglot.model.Ticket
import java.time.LocalDateTime

class TicketRepository {

    private val tickets = mutableListOf<Ticket>()
    private var count: Int = 0

    fun generateTicket(vehicleId: Int, parkingSlotId: Int): Ticket {
        val ticket = Ticket(
            id = generateId(),
            inTime = LocalDateTime.now(),
            outTime = null,
            vehicleId = vehicleId,
            paymentId = null,
            parkingSlotId = parkingSlotId
        )
        tickets.add(ticket)
        return ticket
    }

    private fun generateId(): Int {
        count += 1

        return count
    }
}