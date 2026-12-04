package com.example.localrestapi.repositori

import com.example.localrestapi.apiservice.ServiceApiSiswa
import com.example.localrestapi.modeldata.DataSiswa
import retrofit2.Response

interface RepositoryDataSiswa {
    suspend fun getDataSiswa() : List<DataSiswa>
    suspend fun postDataSiswa(dataSiswa: DataSiswa) : Response<Void>
    suspend fun getDataSiswaById(id: Int): DataSiswa
    suspend fun updateDataSiswa(id: Int, dataSiswa: DataSiswa): Response<Void>
    suspend fun deleteDataSiswa(id: Int): Response<Void>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
): RepositoryDataSiswa {
    override suspend fun getDataSiswa() : List<DataSiswa> =
        serviceApiSiswa.getSiswa()

    override suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void> =
        serviceApiSiswa.postSiswa(dataSiswa)

    override suspend fun getDataSiswaById(id: Int): DataSiswa =
        serviceApiSiswa.getSiswaById(id)

    override suspend fun updateDataSiswa(id: Int, dataSiswa: DataSiswa): Response<Void> =
        serviceApiSiswa.updateSiswa(id, dataSiswa)

    override suspend fun deleteDataSiswa(id: Int): Response<Void> =
        serviceApiSiswa.deleteSiswa(id)
}