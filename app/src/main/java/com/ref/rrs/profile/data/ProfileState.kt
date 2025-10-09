package com.ref.rrs.profile.data

data class ProfileState(
    val firstName: String = "",
    val lastName: String = "",
    val username: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val password: String = "********",
    val profileImage: Int? = null
) {
    fun update(
        firstName: String? = null,
        lastName: String? = null,
        username: String? = null,
        email: String? = null,
        phoneNumber: String? = null,
        password: String? = null,
        profileImage: Int? = null
    ): ProfileState {
        return this.copy(
            firstName = firstName ?: this.firstName,
            lastName = lastName ?: this.lastName,
            username = username ?: this.username,
            email = email ?: this.email,
            phoneNumber = phoneNumber ?: this.phoneNumber,
            password = password ?: this.password,
            profileImage = profileImage ?: this.profileImage
        )
    }
}