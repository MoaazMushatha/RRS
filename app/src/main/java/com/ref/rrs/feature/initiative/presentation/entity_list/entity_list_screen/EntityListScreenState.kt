package com.ref.rrs.feature.initiative.presentation.entity_list.entity_list_screen

import com.ref.rrs.feature.initiative.domain.model.Role

data class EntityListScreenState<T>(
    val currentUserRole: Role? = null,
    val query: String = "",
    val items: List<T> = emptyList(),
    val loading: Boolean = false
)