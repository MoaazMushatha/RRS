package com.ref.rrs.feature

import androidx.lifecycle.ViewModel
import com.ref.rrs.feature.profile.SharedPrefsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class RRSNavHostViewModel @Inject constructor(
    private val sharedPrefsRepository: SharedPrefsRepository
) : ViewModel() {

    fun getCurrentUserId(): String {
        return sharedPrefsRepository.getCurrentUserId()
    }
}