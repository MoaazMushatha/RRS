package com.ref.rrs.feature.initiative.domain.repository

import android.net.Uri
import com.ref.rrs.feature.initiative.domain.model.Entity
import com.ref.rrs.feature.initiative.domain.model.Initiative
import com.ref.rrs.feature.initiative.domain.model.Supply
import com.ref.rrs.feature.initiative.domain.model.Transport

typealias SupplyId = String
typealias TransportId = String
typealias BeneficiaryId = String
typealias BeneficiaryImageUrl = String
typealias PhotographerId = String
typealias PhotographerImageUrl = String
typealias VolunteerId = String
typealias VolunteerImageUrl = String

interface InitiativeRepository {

    //region Initiative
    suspend fun getInitiative(initiativeId: String): Initiative
    //endregion

    //region EntityList
    //region Photographers
    suspend fun getAllPhotographersOfInitiative(initiativeId: String) : List<Entity.Photographer>

    suspend fun uploadPhotographerImage(uri: Uri) : PhotographerImageUrl

    suspend fun addPhotographerToInitiative(
        initiativeId: String,
        photographer: Entity.Photographer
    ) : PhotographerId

    suspend fun updatePhotographerOfInitiative(
        initiativeId: String,
        photographer: Entity.Photographer
    )

    suspend fun deletePhotographerFromInitiative(
        initiativeId: String,
        photographerId: String
    )
    //endregion

    //region Beneficiaries
    suspend fun getAllBeneficiariesOfInitiative(initiativeId: String) : List<Entity.Beneficiary>

    suspend fun uploadBeneficiaryImage(
        uri: Uri
    ) : BeneficiaryImageUrl

    suspend fun addBeneficiaryToInitiative(
        initiativeId: String,
        beneficiary: Entity.Beneficiary
    ) : BeneficiaryId

    suspend fun updateBeneficiaryOfInitiative(
        initiativeId: String,
        beneficiary: Entity.Beneficiary
    )

    suspend fun deleteBeneficiaryFromInitiative(
        initiativeId: String,
        beneficiaryId: String
    )
    //endregion

    //region Volunteers
    suspend fun getAllVolunteersOfInitiative(initiativeId: String): List<Entity.Volunteer>

    suspend fun uploadVolunteerImage(uri: Uri) : VolunteerImageUrl

    suspend fun addVolunteerToInitiative(
        initiativeId: String,
        volunteer: Entity.Volunteer
    ) : VolunteerId

    suspend fun updateVolunteerOfInitiative(
        initiativeId: String,
        volunteer: Entity.Volunteer
    )

    suspend fun deleteVolunteerFromInitiative(
        initiativeId: String,
        volunteerId: String
    )
    //endregion
    //endregion

    //region SuppliesInventory
    //region Supply
    suspend fun addSupplyToInitiative(
        initiativeId: String,
        supply: Supply
    ) : SupplyId

    suspend fun updateSupplyOfInitiative(
        initiativeId: String,
        supply: Supply
    )

    suspend fun getAllSuppliesOfInitiative(
        initiativeId: String
    ) : List<Supply>

    suspend fun deleteSupplyFromInitiative(
        initiativeId: String,
        supplyId: String
    )
    //endregion

    //region Transport
    suspend fun addTransportToInitiative(
        initiativeId: String,
        transport: Transport
    ) : TransportId

    suspend fun updateTransportOfInitiative(
        initiativeId: String,
        transport: Transport
    )

    suspend fun getAllTransportsOfInitiative(
        initiativeId: String
    ) : List<Transport>

    suspend fun deleteTransportFromInitiative(
        initiativeId: String,
        transportId: String
    )
    //endregion

    //region Receiving Supply
    suspend fun changeSupplyDeliveredState(
        initiativeId: String,
        supplyId: String,
        delivered: Boolean
    )
    //endregion
    //endregion
}