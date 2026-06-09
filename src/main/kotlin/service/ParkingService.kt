package com.parkinglot.service

import com.parkinglot.enums.SlotStatus
import com.parkinglot.enums.VehicleType
import com.parkinglot.model.ParkingLot
import com.parkinglot.model.Ticket
import com.parkinglot.model.Vehicle
import com.parkinglot.repository.ParkingRepository
import com.parkinglot.repository.TicketRepository
import kotlinx.coroutines.flow.StateFlow
import java.time.LocalDateTime

class ParkingService(
    private val parkingRepository: ParkingRepository,
    private val ticketRepository: TicketRepository,
) {

    fun enterParking(vehicleType: VehicleType, vehicleNumber: String): Ticket? {
        val vehicleId = parkingRepository.generateVehicleId()
        val vehicle = Vehicle(
            id = vehicleId,
            vehicleNumber = vehicleNumber,
            vehicleType = vehicleType
        )
        val slotId: Int? = findAvailableSlot(vehicleType)
        if (slotId != null) {
            updateSlotStatus(slotId = slotId, status = SlotStatus.OCCUPIED)
        } else return null

        val ticket = ticketRepository.generateTicket(
            vehicleId = vehicle.id,
            parkingSlotId = slotId
        )
        return ticket
    }

    fun updateSlotStatus(slotId: Int, status: SlotStatus) {
        parkingRepository.updateSlotStatus(slotId, status)
    }

    fun exitParking() {

    }

    fun getParkingLot(): StateFlow<ParkingLot> = parkingRepository.getParkingLot()


    fun findAvailableSlot(vehicleType: VehicleType): Int? {

        return parkingRepository.findAvailableSlots(vehicleType)

    }
}