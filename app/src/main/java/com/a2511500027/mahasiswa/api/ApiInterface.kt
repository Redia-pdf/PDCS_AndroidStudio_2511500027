package com.a2511500027.mahasiswa.api
import com.a2511500027.mahasiswa.model.MahasiswaResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiInterface {
    @GET("mahasiswa.php")
    suspend fun getDaftarMahasiswa(): Response<MahasiswaResponse>
}