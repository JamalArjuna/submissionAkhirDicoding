package learn.jamalarjuna.dicodingsubmision1.model.network


import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import learn.jamalarjuna.dicodingsubmision1.model.network.APIServices
import kotlin.jvm.java

object APIConfig {

    private const val BASE_URL = "https://event-api.dicoding.dev/"

        fun getApiService(): APIServices {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(APIServices::class.java)
    }
}