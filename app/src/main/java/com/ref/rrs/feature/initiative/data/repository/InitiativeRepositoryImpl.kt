package com.ref.rrs.feature.initiative.data.repository

import android.net.Uri
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import com.ref.rrs.feature.dashboard.domain.model.InitiativeStatus
import com.ref.rrs.feature.initiative.domain.model.Entity
import com.ref.rrs.feature.initiative.domain.model.Initiative
import com.ref.rrs.feature.initiative.domain.model.Media
import com.ref.rrs.feature.initiative.domain.model.Supply
import com.ref.rrs.feature.initiative.domain.model.Transport
import com.ref.rrs.feature.initiative.domain.model.TransportStatus
import com.ref.rrs.feature.initiative.domain.repository.AttachmentFileUrl
import com.ref.rrs.feature.initiative.domain.repository.AttachmentId
import com.ref.rrs.feature.initiative.domain.repository.BeneficiaryId
import com.ref.rrs.feature.initiative.domain.repository.BeneficiaryImageUrl
import com.ref.rrs.feature.initiative.domain.repository.InitiativeRepository
import com.ref.rrs.feature.initiative.domain.repository.MediaEvidenceFileUrl
import com.ref.rrs.feature.initiative.domain.repository.MediaEvidenceId
import com.ref.rrs.feature.initiative.domain.repository.PhotographerId
import com.ref.rrs.feature.initiative.domain.repository.PhotographerImageUrl
import com.ref.rrs.feature.initiative.domain.repository.SupplyId
import com.ref.rrs.feature.initiative.domain.repository.TransportId
import com.ref.rrs.feature.initiative.domain.repository.VolunteerId
import com.ref.rrs.feature.initiative.domain.repository.VolunteerImageUrl
import kotlinx.coroutines.tasks.await
import java.util.Date
import kotlin.collections.mapOf

class InitiativeRepositoryImpl(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage
) : InitiativeRepository {

    override suspend fun getInitiative(initiativeId: String): Initiative {
        val document = firestore.collection("initiatives")
            .document(initiativeId)
            .get()
            .await()

        if (!document.exists())
            throw IllegalArgumentException("Initiative of {$initiativeId} not found")

        val startDate = document.getTimestamp("startDate")?.toDate() ?: Date()
        val endDate = document.getTimestamp("endDate")?.toDate() ?: Date()

        return Initiative(
            id = document.id,
            title = document.getString("title")!!,
            description = document.getString("description")!!,
            startDate = document.getDate("startDate")!!.time,
            endDate = document.getDate("endDate")!!.time,
            coordinatorId = document.getString("coordinatorId")!!,
            executorId = document.getString("executorId")!!,
            status = Date().time
                .let { time ->
                    when {
                        time > endDate.time -> InitiativeStatus.Finished.name
                        time < startDate.time -> InitiativeStatus.ToBeMade.name
                        else -> InitiativeStatus.Running.name
                    }
                }
        )
    }

    override suspend fun addSupplyToInitiative(
        initiativeId: String,
        supply: Supply
    ): SupplyId {
        val document = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("supplies")
            .add(supply)
            .await()

        return document.id
    }

    override suspend fun updateSupplyOfInitiative(
        initiativeId: String,
        supply: Supply
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("supplies")
            .document(supply.id)
            .set(supply)
            .await()
    }

    override suspend fun getAllSuppliesOfInitiative(initiativeId: String): List<Supply> {
        val snapshot = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("supplies")
            .get()
            .await()

        return snapshot.documents
            .map { document ->
                Supply(
                    id = document.id,
                    name = document.getString("name")!!,
                    quantity = document.getLong("quantity")!!.toInt(),
                    supplierName = document.getString("supplierName")!!,
                    supplierAddress = document.getString("supplierAddress")!!,
                    supplierPhone = document.getString("supplierPhone")!!,
                    expectedArrivalTimestamp = document.getLong("expectedArrivalTimestamp")!!,
                    delivered = document.getBoolean("delivered")!!,
                    notes = document.getString("notes")!!
                )
            }
    }

    override suspend fun deleteSupplyFromInitiative(
        initiativeId: String,
        supplyId: String
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("supplies")
            .document(supplyId)
            .delete()
            .await()
    }

    override suspend fun addTransportToInitiative(
        initiativeId: String,
        transport: Transport
    ): TransportId {
        val document = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("transports")
            .add(
                mapOf(
                    "driverName" to transport.driverName,
                    "eta" to transport.eta,
                    "status" to transport.status.name,
                    "supplyId" to transport.supplyId,
                    "capacityUnits" to transport.capacityUnits,
                    "phoneNumber" to transport.phoneNumber
                )
            )
            .await()

        return document.id
    }

    override suspend fun updateTransportOfInitiative(
        initiativeId: String,
        transport: Transport
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("transports")
            .document(transport.id)
            .set(
                mapOf(
                    "id" to transport.id,
                    "driverName" to transport.driverName,
                    "eta" to transport.eta,
                    "status" to transport.status.name,
                    "supplyId" to transport.supplyId,
                    "capacityUnits" to transport.capacityUnits,
                    "phoneNumber" to transport.phoneNumber
                )
            )
            .await()
    }

    override suspend fun getAllTransportsOfInitiative(initiativeId: String): List<Transport> {
        val documents = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("transports")
            .get()
            .await()

        return documents.map { document ->
            Transport(
                id = document.id,
                driverName = document.getString("driverName")!!,
                eta = document.getLong("eta")!!,
                status = TransportStatus.valueOf(document.getString("status")!!),
                supplyId = document.getString("supplyId")!!,
                capacityUnits = document.getLong("capacityUnits")!!.toInt(),
                phoneNumber = document.getString("phoneNumber")!!
            )
        }
    }

    override suspend fun deleteTransportFromInitiative(
        initiativeId: String,
        transportId: String
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("transports")
            .document(transportId)
            .delete()
            .await()
    }

    override suspend fun changeSupplyDeliveredState(
        initiativeId: String,
        supplyId: String,
        delivered: Boolean
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("supplies")
            .document(supplyId)
            .update("delivered", delivered)
            .await()
    }

    override suspend fun getAllPhotographersOfInitiative(initiativeId: String): List<Entity.Photographer> {
        val documents = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("photographers")
            .get()
            .await()

        return documents.map { document ->
            Entity.Photographer(
                id = document.id,
                name = document.getString("name")!!,
                phone = document.getString("phone")!!,
                phoneAlt = document.getString("phoneAlt")!!,
                notes = document.getString("notes")!!,
                imageUrl = document.getString("imageUrl")!!
            )
        }
    }

    override suspend fun uploadPhotographerImage(uri: Uri): PhotographerImageUrl {
        val ref = storage.reference
            .child("images")
            .child("photographers")
            .child("${System.currentTimeMillis()}.png")

        ref.putFile(uri).await()

        return ref.downloadUrl.await().toString()
    }

    override suspend fun addPhotographerToInitiative(
        initiativeId: String,
        photographer: Entity.Photographer
    ): PhotographerId {
        val document = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("photographers")
            .add(photographer)
            .await()

        return document.id
    }

    override suspend fun updatePhotographerOfInitiative(
        initiativeId: String,
        photographer: Entity.Photographer
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("photographers")
            .document(photographer.id)
            .set(photographer)
            .await()
    }

    override suspend fun deletePhotographerFromInitiative(
        initiativeId: String,
        photographerId: String
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("photographers")
            .document(photographerId)
            .delete()
            .await()
    }

    override suspend fun getAllBeneficiariesOfInitiative(initiativeId: String): List<Entity.Beneficiary> {
        val documents = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("beneficiaries")
            .get()
            .await()

        return documents.map { document ->
            Entity.Beneficiary(
                id = document.id,
                name = document.getString("name")!!,
                phone = document.getString("phone")!!,
                phoneAlt = document.getString("phoneAlt")!!,
                address = document.getString("address")!!,
                noOfPeople = document.getLong("noOfPeople")!!.toInt(),
                delivered = document.getBoolean("delivered")!!,
                deliveredAt = document.getLong("deliveredAt")!!,
                notes = document.getString("notes")!!,
                imageUrl = document.getString("imageUrl")!!
            )
        }
    }

    override suspend fun uploadBeneficiaryImage(uri: Uri): BeneficiaryImageUrl {
        val ref = storage.reference
            .child("images")
            .child("beneficiaries")
            .child("${System.currentTimeMillis()}.png")

        ref.putFile(uri).await()

        return ref.downloadUrl.await().toString()
    }

    override suspend fun addBeneficiaryToInitiative(
        initiativeId: String,
        beneficiary: Entity.Beneficiary
    ): BeneficiaryId {
        val document = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("beneficiaries")
            .add(beneficiary)
            .await()

        return document.id
    }

    override suspend fun updateBeneficiaryOfInitiative(
        initiativeId: String,
        beneficiary: Entity.Beneficiary
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("beneficiaries")
            .document(beneficiary.id)
            .set(beneficiary)
            .await()
    }

    override suspend fun deleteBeneficiaryFromInitiative(
        initiativeId: String,
        beneficiaryId: String
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("beneficiaries")
            .document(beneficiaryId)
            .delete()
            .await()
    }

    override suspend fun getAllVolunteersOfInitiative(initiativeId: String): List<Entity.Volunteer> {
        val documents = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("volunteers")
            .get()
            .await()

        return documents.map { document ->
            Entity.Volunteer(
                id = document.id,
                name = document.getString("name")!!,
                phone = document.getString("phone")!!,
                phoneAlt = document.getString("phoneAlt")!!,
                role = document.getString("role")!!,
                assignedMissions = document.get("assignedMissions")!! as List<String>,
                notes = document.getString("notes")!!,
                imageUrl = document.getString("imageUrl")!!
            )
        }
    }

    override suspend fun uploadVolunteerImage(uri: Uri): VolunteerImageUrl {
        val ref = storage.reference
            .child("images")
            .child("volunteers")
            .child("${System.currentTimeMillis()}.png")

        ref.putFile(uri).await()

        return ref.downloadUrl.await().toString()
    }

    override suspend fun addVolunteerToInitiative(
        initiativeId: String,
        volunteer: Entity.Volunteer
    ): VolunteerId {
        val document = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("volunteers")
            .add(volunteer)
            .await()

        return document.id
    }

    override suspend fun updateVolunteerOfInitiative(
        initiativeId: String,
        volunteer: Entity.Volunteer
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("volunteers")
            .document(volunteer.id)
            .set(volunteer)
            .await()
    }

    override suspend fun deleteVolunteerFromInitiative(
        initiativeId: String,
        volunteerId: String
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("volunteers")
            .document(volunteerId)
            .delete()
            .await()
    }

    override suspend fun getAllAttachmentsOfInitiative(initiativeId: String): List<Media> {
        val documents = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("attachments")
            .get()
            .await()

        return documents.map { document ->
            Media(
                id = document.id,
                type = document.getString("type")!!,
                createdAt = document.getLong("createdAt")!!,
                fileUrl = document.getString("fileUrl")!!
            )
        }
    }

    override suspend fun uploadAttachmentFile(uri: Uri, mimeType: String): AttachmentFileUrl {
        val ref = storage.reference
            .child("attachments")
            .child("${System.currentTimeMillis()}.$mimeType")

        ref.putFile(uri).await()

        return ref.downloadUrl.await().toString()
    }

    override suspend fun addAttachmentToInitiative(
        initiativeId: String,
        attachment: Media
    ): AttachmentId {
        val document = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("attachments")
            .add(attachment)
            .await()

        return document.id
    }

    override suspend fun deleteAttachmentFromInitiative(
        initiativeId: String,
        attachmentId: String
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("attachments")
            .document(attachmentId)
            .delete()
            .await()
    }

    override suspend fun getAllMediaEvidencesOfInitiative(initiativeId: String): List<Media> {
        val documents = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("media_evidences")
            .get()
            .await()

        return documents.map { document ->
            Media(
                id = document.id,
                type = document.getString("type")!!,
                createdAt = document.getLong("createdAt")!!,
                fileUrl = document.getString("imageUrl")!!
            )
        }
    }

    override suspend fun uploadMediaEvidenceFile(
        uri: Uri,
        mimeType: String
    ): MediaEvidenceFileUrl {
        val ref = storage.reference
            .child("media_evidences")
            .child("${System.currentTimeMillis()}.$mimeType")

        ref.putFile(uri).await()

        return ref.downloadUrl.await().toString()
    }

    override suspend fun addMediaEvidenceToInitiative(
        initiativeId: String,
        mediaEvidence: Media
    ): MediaEvidenceId {
        val document = firestore.collection("initiatives")
            .document(initiativeId)
            .collection("media_evidences")
            .add(mediaEvidence)
            .await()

        return document.id
    }

    override suspend fun deleteMediaEvidenceFromInitiative(
        initiativeId: String,
        mediaEvidenceId: String
    ) {
        firestore.collection("initiatives")
            .document(initiativeId)
            .collection("media_evidences")
            .document(mediaEvidenceId)
            .delete()
            .await()
    }
}