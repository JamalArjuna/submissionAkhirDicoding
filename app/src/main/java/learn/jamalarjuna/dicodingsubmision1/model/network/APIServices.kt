package learn.jamalarjuna.dicodingsubmision1.model.network

import learn.jamalarjuna.dicodingsubmision1.model.DetailEventResponse
import learn.jamalarjuna.dicodingsubmision1.model.EventResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface APIServices {
    @GET("events")
    suspend fun getEvents(
        @Query("active") active: Int
    ): EventResponse

    @GET("events/{id}")
    suspend fun getDetailEvent(
        @Path("id") id: Int
    ): DetailEventResponse
}