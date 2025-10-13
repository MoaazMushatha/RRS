package com.ref.rrs.feature.initiative.domain.model

import java.time.LocalDate
import java.util.UUID

data class Delivery(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val expectedQty: Int,
    val supplierName: String?,
    val supplierAddress: String?,
    val supplierPhone: String?,
    val expectedArrival: LocalDate?,
    val received: Boolean = false
)