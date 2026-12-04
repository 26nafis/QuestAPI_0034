package com.example.localrestapi.uicontroller.route

import com.example.localrestapi.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit_siswa/{id}"
    override val titleRes = R.string.edit_siswa
    const val idArg = "id"
    fun createRoute(id: Int) = "edit_siswa/$id"
}
