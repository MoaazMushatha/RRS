package com.ref.rrs.feature.initiative.presentation.initiative_screen

import com.ref.rrs.feature.initiative.domain.model.Initiative
import com.ref.rrs.feature.initiative.domain.model.User

data class InitiativeScreenState(
    val selectedIndex: Int = 0,
    val initiative: Initiative? = null,
    val admin: User? = null,
    val coordinator: User? = null,
    val executor: User? = null,
    val loading: Boolean = false
)