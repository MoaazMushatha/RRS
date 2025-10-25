package com.ref.rrs.feature.initiative.presentation.entity_list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.ref.rrs.feature.initiative.domain.model.Entity
import com.ref.rrs.feature.initiative.presentation.entity_list.add_edit_entity_screen.AddEditEntityScreenViewModel

class EntityListNavHostViewModel : ViewModel() {

    var entity: Entity? = null

    var navigateUpObject by mutableStateOf<AddEditEntityScreenViewModel.UiAction.NavigateUp?>(null)
}