package com.parkinglot.model

import com.parkinglot.enums.VehicleType

data class Vehicle (val id:Int,
                    val vehicleNumber:String,
                    val vehicleType:Enum<VehicleType>,)