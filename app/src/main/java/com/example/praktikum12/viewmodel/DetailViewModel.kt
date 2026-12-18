package com.example.praktikum12.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.praktikum12.modeldata.Siswa
import com.example.praktikum12.repositori.RepositorySiswa
import com.example.praktikum12.view.route.DestinasiDetail
import kotlinx.coroutines.launch

sealed interface DetailUiState {
    data class Success(val siswa: Siswa) : DetailUiState
    object Error : DetailUiState
    object Loading : DetailUiState
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    val idSiswa: Long = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var detailUiState: DetailUiState by mutableStateOf(DetailUiState.Loading)
        private set

    init {
        getSiswaById()
    }

    fun getSiswaById() {
        viewModelScope.launch {
            detailUiState = DetailUiState.Loading
            val siswa = repositorySiswa.getSiswaById(idSiswa)
            detailUiState = if (siswa != null) {
                DetailUiState.Success(siswa)
            } else {
                DetailUiState.Error
            }
        }
    }

    suspend fun deleteSiswa() {
        repositorySiswa.deleteSiswa(idSiswa)
    }
}
