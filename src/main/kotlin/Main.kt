package com.parkinglot

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.DropdownMenu
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogWindow
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.parkinglot.enums.PaymentStatus
import com.parkinglot.enums.SlotStatus
import com.parkinglot.enums.VehicleType
import com.parkinglot.model.Ticket
import com.parkinglot.repository.ParkingRepository
import com.parkinglot.repository.PaymentRepository
import com.parkinglot.repository.TicketRepository
import com.parkinglot.service.ParkingService
import com.parkinglot.ui.Colors
import java.time.format.DateTimeFormatter


fun main() = application {
    val parkingService by remember {
        mutableStateOf(
            ParkingService(
                ParkingRepository(),
                TicketRepository(),
                PaymentRepository()
            )
        )
    }
    val parkingLot by remember { mutableStateOf(parkingService.getParkingLot()) }
    var refresh by remember { mutableStateOf(0) }
//    val availableSlot by remember { mutableStateOf(parkingService.findAvailableSlot()) }
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a")

    var vehicleType by remember { mutableStateOf<VehicleType?>(null) }

    var vehicleNumber by remember { mutableStateOf("") }

    var showEntryDialog by remember { mutableStateOf(false) }
    var selectedFloor by remember { mutableStateOf(1) }

    var ticket by remember { mutableStateOf<Ticket?>(null) }
    fun onEnterParking() {
        if (vehicleType == null || vehicleNumber.length == 0) return

        val ticketSlip = parkingService.enterParking(
            vehicleType = vehicleType!!,
            vehicleNumber = vehicleNumber
        )
//        println(ticketSlip)
        ticket = ticketSlip
    }


    fun onExitParking() {
        if (ticket?.id == null) return

        ticket = parkingService.exitParking(
            ticketId = ticket!!.id!!,
            inTime = ticket!!.inTime,
            status = PaymentStatus.SUCESSED
        )
        refresh++
    }

    fun getVehicleEmoji(vehicleType: VehicleType)
            : String {
        return when (vehicleType) {
            VehicleType.CAR -> "🚙"

            VehicleType.TRUCK -> "🚛"

            VehicleType.BIKE -> "🏍️"


        }
    }


    Window(
        onCloseRequest = ::exitApplication,
        title = "Parking Lot"
    ) {
        Text("", Modifier.padding(refresh.dp))
        Column(
            modifier = Modifier.fillMaxSize().background(
                color = Colors.OFF_WHITE.value,

                ), horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row {
                parkingLot.value.parkingFloorList?.forEach { floor ->
                    Button(
                        onClick = { selectedFloor = floor.key },
                        modifier = Modifier.padding(8.dp),
//                  enabled = TODO(),
//                  interactionSource = TODO(),
//                  elevation = TODO(),
//                  shape = TODO(),
//                  border = TODO(),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Colors.TEAL.value,
                            contentColor = Colors.OFF_WHITE.value
                        ),
//                  contentPadding = TODO(),
                        content = { Text("${floor.key}") },
                    )
                }
            }
            FlowRow() {
                parkingLot.value.parkingFloorList.forEach { floor ->

                    if (floor.key == selectedFloor)
                        floor.value.parkingSlotList.forEach { slot ->
                            Box(
                                modifier = Modifier.padding(8.dp)
                                    .border(1.dp, color = Color.White, RoundedCornerShape(4.dp)).background(
                                        if (slot.value.status == SlotStatus.AVAILABLE) Colors.FAINT_GRAY.value else Colors.SKY_BLUE.value,
                                        RoundedCornerShape(4.dp)
                                    )
                            ) {
                                Text(
                                    getVehicleEmoji(slot.value.vehicleType as VehicleType),
                                    modifier = Modifier.padding(8.dp),
                                )

                            }
                        }
                }
            }
            if (ticket == null) {
                Row {
                    Button(
                        onClick = { showEntryDialog = true },
                        modifier = Modifier.padding(8.dp),
//                  enabled = TODO(),
//                  interactionSource = TODO(),
//                  elevation = TODO(),
//                  shape = TODO(),
//                  border = TODO(),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Colors.ORANGE.value,
                            contentColor = Color.White
                        ),
//                  contentPadding = TODO(),
                        content = { Text("Enter Parking Lot") },
                    )

                }
            }
            if (ticket != null) {
                Box(
                ) {
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .border(
                                1.dp,
                                Color.Gray,
                                RoundedCornerShape(8.dp)
                            ).background(color = Colors.LIGHT_BLUE.value, shape = RoundedCornerShape(8.dp))
                            .padding(16.dp)
                    ) {
                        ticket?.let {

                            Text("🎫 Parking Ticket")
                            Spacer(Modifier.height(12.dp))

                            Text("Ticket ID: ${it.id}")
                            Text("Vehicle ID: ${it.vehicleId}")
                            Text("Slot ID: ${it.parkingSlotId}")

                            Spacer(Modifier.height(5.dp))

                            Text("Entry Time:")
                            val formatedDate = formatter.format(it.inTime)

                            Text("${formatedDate}")

                            if (it.outTime != null) {
                                val formatedDate = formatter.format(it.outTime)
                                Spacer(Modifier.height(8.dp))
                                Text("Exit Time:")
                                Text("${formatedDate}")
                            }

                            if (it.paymentId != null) {

                                Spacer(Modifier.height(8.dp))
                                Text("Payment ID:")
                                Text("${it.paymentId}")
                            }
                        }
                    }
                }

                if (ticket?.paymentId == null) {
                    Button(
                        onClick = { onExitParking() },
                        modifier = Modifier.padding(8.dp),
//                  enabled = TODO(),
//                  interactionSource = TODO(),
//                  elevation = TODO(),
//                  shape = TODO(),
//                  border = TODO(),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Colors.ORANGE.value,
                            contentColor = Color.White
                        ),
//                  contentPadding = TODO(),
                        content = { Text("Exit Parking Lot") },
                    )
                }
            }



            if (showEntryDialog) {
                DialogWindow(
                    onCloseRequest = {
                        showEntryDialog = false
                    },
                    title = "Enter Car Detail",
                ) {
                    var expanded by remember { mutableStateOf(false) }
                    Column {
                        OutlinedTextField(
                            value = vehicleNumber,
                            onValueChange = { vehicleNumber = it },

                            placeholder = { Text("Enter Vehicle Number") },
                            modifier = Modifier.fillMaxWidth().padding(8.dp),

                            )
                        Spacer(Modifier.height(8.dp))

                        Box(
                            modifier = Modifier.fillMaxWidth().padding(8.dp)
                                .border(
                                    width = 1.dp,
                                    color = Color.Gray,
                                    shape = RoundedCornerShape(4.dp)
                                ).clickable {
                                    expanded = true
                                }
                        ) {
                            Text(
                                text = vehicleType?.type ?: "Select Vehicle Type",
                                modifier = Modifier
                                    .padding(8.dp)

                            )
                        }

                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            VehicleType.entries.forEach { v ->

                                Box(
                                    modifier = Modifier.fillMaxWidth().clickable(onClick = {
                                        vehicleType = v
                                        expanded = false
                                    })

                                ) {
                                    Text(v.type, modifier = Modifier.padding(8.dp))
                                }
                            }
                        }

                        Button(
                            onClick = {
                                onEnterParking()
                                showEntryDialog = false
                            },
                            modifier = Modifier.padding(8.dp),
//                  enabled = TODO(),
//                  interactionSource = TODO(),
//                  elevation = TODO(),
//                  shape = TODO(),
//                  border = TODO(),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = Colors.TEAL.value,
                                contentColor = Color.White
                            ),
//                  contentPadding = TODO(),
                            content = { Text("Submit") },
                        )
                    }

                }
            }
        }
    }


}


