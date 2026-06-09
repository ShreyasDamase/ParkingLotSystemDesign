package com.parkinglot.repository

import com.parkinglot.enums.PaymentStatus
import com.parkinglot.enums.SlotStatus
import com.parkinglot.enums.VehicleType
import com.parkinglot.model.ParkingFloor
import com.parkinglot.model.ParkingLot
import com.parkinglot.model.ParkingSlot
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDateTime

class ParkingRepository {
    private var count = 0
    private val parkingLotInitial = ParkingLot(
        id = 0,
        parkingFloorList = mutableMapOf(
            1 to ParkingFloor(
                id = 1, parkingLotId = 0,
                parkingSlotList = mutableMapOf(
                    1 to ParkingSlot(11, VehicleType.BIKE, SlotStatus.AVAILABLE, 1),
                    2 to ParkingSlot(12, VehicleType.CAR, SlotStatus.AVAILABLE, 1),
                    3 to ParkingSlot(13, VehicleType.TRUCK, SlotStatus.AVAILABLE, 1),
                    4 to ParkingSlot(14, VehicleType.BIKE, SlotStatus.AVAILABLE, 1),
                    5 to ParkingSlot(15, VehicleType.TRUCK, SlotStatus.AVAILABLE, 1),
                    6 to ParkingSlot(16, VehicleType.CAR, SlotStatus.AVAILABLE, 1),
                    7 to ParkingSlot(17, VehicleType.TRUCK, SlotStatus.AVAILABLE, 1),
                    8 to ParkingSlot(18, VehicleType.BIKE, SlotStatus.AVAILABLE, 1),
                    9 to ParkingSlot(19, VehicleType.TRUCK, SlotStatus.AVAILABLE, 1),
                    10 to ParkingSlot(20, VehicleType.CAR, SlotStatus.AVAILABLE, 1),
                )
            ),
            2 to ParkingFloor(
                id = 2, parkingLotId = 0,
                parkingSlotList = mutableMapOf(
                    1 to ParkingSlot(21, VehicleType.CAR, SlotStatus.AVAILABLE, 2),
                    2 to ParkingSlot(22, VehicleType.CAR, SlotStatus.AVAILABLE, 2),
                    3 to ParkingSlot(23, VehicleType.BIKE, SlotStatus.AVAILABLE, 2),
                    4 to ParkingSlot(24, VehicleType.BIKE, SlotStatus.AVAILABLE, 2),
                    5 to ParkingSlot(25, VehicleType.TRUCK, SlotStatus.AVAILABLE, 2),
                    6 to ParkingSlot(26, VehicleType.CAR, SlotStatus.AVAILABLE, 2),
                    7 to ParkingSlot(27, VehicleType.CAR, SlotStatus.AVAILABLE, 2),
                    8 to ParkingSlot(28, VehicleType.BIKE, SlotStatus.AVAILABLE, 2),
                    9 to ParkingSlot(29, VehicleType.TRUCK, SlotStatus.AVAILABLE, 2),
                    10 to ParkingSlot(30, VehicleType.CAR, SlotStatus.AVAILABLE, 2),
                )
            ),
            3 to ParkingFloor(
                id = 3, parkingLotId = 0,
                parkingSlotList = mutableMapOf(
                    1 to ParkingSlot(31, VehicleType.CAR, SlotStatus.AVAILABLE, 3),
                    2 to ParkingSlot(32, VehicleType.BIKE, SlotStatus.AVAILABLE, 3),
                    3 to ParkingSlot(33, VehicleType.CAR, SlotStatus.AVAILABLE, 3),
                    4 to ParkingSlot(34, VehicleType.BIKE, SlotStatus.AVAILABLE, 3),
                    5 to ParkingSlot(35, VehicleType.TRUCK, SlotStatus.AVAILABLE, 3),
                    6 to ParkingSlot(36, VehicleType.CAR, SlotStatus.AVAILABLE, 3),
                    7 to ParkingSlot(37, VehicleType.TRUCK, SlotStatus.AVAILABLE, 3),
                    8 to ParkingSlot(38, VehicleType.BIKE, SlotStatus.AVAILABLE, 3),
                    9 to ParkingSlot(39, VehicleType.TRUCK, SlotStatus.AVAILABLE, 3),
                    10 to ParkingSlot(40, VehicleType.CAR, SlotStatus.AVAILABLE, 3),
                )
            ),
            4 to ParkingFloor(
                id = 4, parkingLotId = 0,
                parkingSlotList = mutableMapOf(
                    1 to ParkingSlot(41, VehicleType.BIKE, SlotStatus.AVAILABLE, 4),
                    2 to ParkingSlot(42, VehicleType.CAR, SlotStatus.AVAILABLE, 4),
                    3 to ParkingSlot(43, VehicleType.BIKE, SlotStatus.AVAILABLE, 4),
                    4 to ParkingSlot(44, VehicleType.BIKE, SlotStatus.AVAILABLE, 4),
                    5 to ParkingSlot(45, VehicleType.TRUCK, SlotStatus.AVAILABLE, 4),
                    6 to ParkingSlot(46, VehicleType.CAR, SlotStatus.AVAILABLE, 4),
                    7 to ParkingSlot(47, VehicleType.TRUCK, SlotStatus.AVAILABLE, 4),
                    8 to ParkingSlot(48, VehicleType.BIKE, SlotStatus.AVAILABLE, 4),
                    9 to ParkingSlot(49, VehicleType.TRUCK, SlotStatus.AVAILABLE, 4),
                    10 to ParkingSlot(50, VehicleType.CAR, SlotStatus.AVAILABLE, 4),
                )
            ),
            5 to ParkingFloor(
                id = 5, parkingLotId = 0,
                parkingSlotList = mutableMapOf(
                    1 to ParkingSlot(51, VehicleType.TRUCK, SlotStatus.AVAILABLE, 5),
                    2 to ParkingSlot(52, VehicleType.CAR, SlotStatus.AVAILABLE, 5),
                    3 to ParkingSlot(53, VehicleType.BIKE, SlotStatus.AVAILABLE, 5),
                    4 to ParkingSlot(54, VehicleType.BIKE, SlotStatus.AVAILABLE, 5),
                    5 to ParkingSlot(55, VehicleType.TRUCK, SlotStatus.AVAILABLE, 5),
                    6 to ParkingSlot(56, VehicleType.CAR, SlotStatus.AVAILABLE, 5),
                    7 to ParkingSlot(57, VehicleType.CAR, SlotStatus.AVAILABLE, 5),
                    8 to ParkingSlot(58, VehicleType.BIKE, SlotStatus.AVAILABLE, 5),
                    9 to ParkingSlot(59, VehicleType.TRUCK, SlotStatus.AVAILABLE, 5),
                    10 to ParkingSlot(60, VehicleType.CAR, SlotStatus.AVAILABLE, 5),
                )
            ),
        )
    )
    private val _parkingLot = MutableStateFlow(parkingLotInitial)

    private val parkingLot = _parkingLot.asStateFlow()
    fun getParkingLot(): StateFlow<ParkingLot> = parkingLot

    fun findAvailableSlots(vehicleType: VehicleType): Int? {
        parkingLot.value.parkingFloorList.values.forEach { it ->
            it.parkingSlotList.values.forEach {
                if (it.vehicleType == vehicleType && it.status == SlotStatus.AVAILABLE) {
                    return it.id
                }
            }
        }
        return null
    }

    fun updateSlotStatus(slotId: Int?, status: SlotStatus) {
        parkingLot.value.parkingFloorList.values.forEach { it ->
            it.parkingSlotList.values.forEach { slot ->
                println(slot)

                if (slot.id == slotId) {
                    slot.status = status
                    println("Updated slot ${slot.id} to $status")

                    return

                }
            }
        }
    }

    fun generateVehicleId(): Int {
        count += 1
        return count
    }

    fun generatepayment(inTime: LocalDateTime, status: PaymentStatus) {}

}