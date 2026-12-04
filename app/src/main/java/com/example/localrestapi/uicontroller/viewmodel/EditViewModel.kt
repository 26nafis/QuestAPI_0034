package com.example.localrestapi.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.localrestapi.repositori.RepositoryDataSiswa
import kotlinx.coroutines.launch

class EditViewModel(private val repository: RepositoryDataSiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set
    var loading by mutableStateOf(true)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    fun loadSiswa(id: Int) {
        viewModelScope.launch {
            loading = true
            error = null
            try {
                uiStateSiswa = repository.getDataSiswaById(id).toUIStateSiswa()
            } catch (e: Exception) {
                error = e.message ?: "Gagal memuat data siswa"
            } finally {
                loading = false
            }
        }
    }

    fun updateUiState(detailsSiswa: DetailsSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailsSiswa = detailsSiswa,
            isEntryValid = detailsSiswa.nama.isNotBlank() &&
                detailsSiswa.alamat.isNotBlank() && detailsSiswa.telpon.isNotBlank()
        )
    }

    suspend fun editSatuSiswa(): Boolean {
        if (!uiStateSiswa.isEntryValid) return false
        return try {
            repository.updateDataSiswa(
                uiStateSiswa.detailsSiswa.id,
                uiStateSiswa.detailsSiswa.toDataSiswa()
            ).isSuccessful
        } catch (e: Exception) {
            error = e.message ?: "Gagal memperbarui data siswa"
            false
        }
    }
}
