package com.example.everysinglecatapp.presentation.catdetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.everysinglecatapp.data.remote.CatApi
import com.example.everysinglecatapp.data.toCatDetails
import com.example.everysinglecatapp.domain.model.CatDetailsState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CatDetailsViewModel @Inject constructor(
    private val catApi: CatApi
) : ViewModel() {

    private val _catDetailsState = MutableStateFlow(CatDetailsState())
    val uiState = _catDetailsState.asStateFlow()

    fun getCatDetails(catId: String) {
        viewModelScope.launch {
            _catDetailsState.update { it.copy(isLoading = true, error = null) }
            try {
                val response = catApi.getCatById(catId)
                _catDetailsState.update {
                    it.copy(
                        isLoading = false,
                        catDetails = response.toCatDetails()
                    )
                }
            } catch (e: Exception){
                _catDetailsState.update { it.copy(isLoading = false,
                    error = e.localizedMessage ?: "Data loading error") }
            }
        }
    }
}