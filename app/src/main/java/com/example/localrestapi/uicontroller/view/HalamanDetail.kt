package com.example.localrestapi.uicontroller.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.localrestapi.uicontroller.viewmodel.DetailViewModel
import com.example.localrestapi.uicontroller.viewmodel.PenyediaViewModel

@Composable
fun DetailSiswaScreen(
    id: Int,
    navigateBack: () -> Unit,
    navigateToEdit: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    LaunchedEffect(id) { viewModel.load(id) }
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        when {
            viewModel.loading -> CircularProgressIndicator()
            viewModel.error != null -> Text(viewModel.error ?: "Gagal memuat data")
            viewModel.siswa != null -> {
                val siswa = viewModel.siswa!!
                Text(siswa.nama)
                Text(siswa.alamat)
                Text(siswa.telpon)
                Button(onClick = { navigateToEdit(siswa.id) }, modifier = Modifier.fillMaxWidth()) {
                    Text("Edit")
                }
                Button(onClick = navigateBack, modifier = Modifier.fillMaxWidth()) {
                    Text("Kembali")
                }
            }
        }
    }
}
