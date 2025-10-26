package com.ref.rrs.feature.initiative.domain.model

data class Supply(
    val id: String,
    val name: String,
    val quantity: Int,
    val supplierName: String,
    val supplierAddress: String,
    val supplierPhone: String,
    val expectedArrivalTimestamp: Long,
    val delivered: Boolean,
    val notes: String
)