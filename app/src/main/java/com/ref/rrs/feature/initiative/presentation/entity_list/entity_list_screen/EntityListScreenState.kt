package com.ref.rrs.feature.initiative.presentation.entity_list.entity_list_screen

data class EntityListScreenState<T>(
    val query: String = "",
    val items: List<T> = emptyList(),
    val loading: Boolean = false
)