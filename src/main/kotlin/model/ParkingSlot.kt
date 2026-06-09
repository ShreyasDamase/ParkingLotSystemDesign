package com.parkinglot.model

import com.parkinglot.enums.SlotStatus
import com.parkinglot.enums.VehicleType

data class ParkingSlot(
    val id: Int,
    val vehicleType: VehicleType,
    var status: SlotStatus,
    val parkingFloorId: Int,
)
