package com.parkinglot.model

data class ParkingLot(val id: Int,val parkingFloorList: MutableMap<Int, ParkingFloor>)
