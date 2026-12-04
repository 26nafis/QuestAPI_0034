package com.example.localrestapi.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.localrestapi.modeldata.DataSiswa
import com.example.localrestapi.repositori.RepositoryDataSiswa
import kotlinx.coroutines.launch

class DetailViewModel(private val repository: RepositoryDataSiswa) : ViewModel() {
    var siswa by mutableStateOf<DataSiswa?>(null)
        private set
    var loading by mutableStateOf(true)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    fun load(id: Int) {
        viewModelScope.launch {
            loading = true
            error = null
            try { siswa = repository.getDataSiswaById(id) }
            catch (e: Exception) { error = e.message ?: "Gagal memuat detail" }
            finally { loading = false }
        }
    }

    suspend fun hapusSiswa(id: Int): Boolean {
        return try {
            val response = repository.deleteDataSiswa(id)
            if (response.isSuccessful) siswa = null
            else error = "Gagal menghapus data (${response.code()})"
            response.isSuccessful
        } catch (e: Exception) {
            error = e.message ?: "Gagal menghapus data"
            false
        }
    }
}
