package com.ref.rrs.feature.initiative.domain.model

data class Transport(
    val id: String,
    val driverName: String,
    val eta: Long,
    val status: TransportStatus = TransportStatus.IN_TRANSIT,
    val supplyId: String,
    val capacityUnits: Int,
    val phoneNumber: String
)
enum class TransportStatus { IN_TRANSIT, DELIVERED }
