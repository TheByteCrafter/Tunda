package com.gvkgroup.tunda.viewModels

import androidx.lifecycle.ViewModel
import com.gvkgroup.tunda.R
import com.gvkgroup.tunda.models.FarmItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class Orders @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
    val title: String,
    val icon: Int,
    val price: Double,
    val status: String,
    val date: String,
    val location: String
)

class TundaViewModel: ViewModel() {

    private val _uiState = MutableStateFlow(TundaUiState.Loading)
    val uiState = _uiState.asStateFlow()


    @OptIn(ExperimentalUuidApi::class)
    val _sampleFarmProducts= listOf<FarmItem>(
        FarmItem(
            id = Uuid.random(),
            title = "Hass Ovacado",
            icon = R.drawable.ic_ovacado,
            location = "Kipkaren Farm",
            price = 100.0
        ),

        FarmItem(
            id = Uuid.random(),
            title = "Heirloom Tomato",
            icon = R.drawable.ic_tomato,
            location = "Naivasha Valley",
            price = 100.0
        ),
        FarmItem(
            id = Uuid.random(),
            title = "Crisp Spinach",
            icon = R.drawable.ic_spinach,
            location = "Limuru Orchads",
            price = 100.0
        ),
        FarmItem(
            id = Uuid.random(),
            title = "Sweet Corn",
            icon = R.drawable.ic_corn,
            location = "Rongai Springs",
            price = 100.0
        ),

    )


    @OptIn(ExperimentalUuidApi::class)
    val sampleOrders=listOf(
        Orders(
            id = Uuid.random(),
            title = "Hass Ovacado",
            icon = R.drawable.ic_ovacado,
            location = "Kipkaren Farm",
            price = 100.0,
            status = "Pending",
            date = "20/11/2026"
        ),
        Orders(
            id = Uuid.random(),
            title = "Heirloom Tomato",
            icon = R.drawable.ic_tomato,
            location = "Naivasha Valley",
            price = 100.0,
            status = "Pending",
            date = "21/11/2026"
        )
    )

    sealed interface TundaUiState{
        object Loading: TundaUiState
        object Success: TundaUiState
    }
}