package com.parkinglot.model

import com.parkinglot.enums.PaymentStatus

data class Payment(val id:String,
    val amount:Int,
    val status:Enum<PaymentStatus>
     )
