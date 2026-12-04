package com.example.localrestapi.uicontroller.route

import com.example.localrestapi.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail_siswa/{id}"
    override val titleRes = R.string.detail_siswa
    const val idArg = "id"
    fun createRoute(id: Int) = "detail_siswa/$id"
}
