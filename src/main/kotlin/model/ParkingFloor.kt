package com.parkinglot.model

data class ParkingFloor(val id: Int,
    val parkingLotId: Int,
    val parkingSlotList: MutableMap<Int, ParkingSlot>
    )
