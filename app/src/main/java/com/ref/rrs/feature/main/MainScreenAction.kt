package com.ref.rrs.feature.main

sealed interface MainScreenAction {
    data class OnPageIndexChange(val index: Int) : MainScreenAction
}