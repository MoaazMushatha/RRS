package com.ref.rrs.feature.initiative.domain.model

import java.time.LocalDate
import java.util.UUID

data class Transport(
    val id: String = UUID.randomUUID().toString(),
    val shippedItemName: String,
    val eta: LocalDate?,
    val status: TransportStatus = TransportStatus.IN_TRANSIT,
    val capacityUnits: Int,
    val phoneNumber: String,
    var assignments: List<String> // supply ids
)
enum class TransportStatus { IN_TRANSIT, DELIVERED }
