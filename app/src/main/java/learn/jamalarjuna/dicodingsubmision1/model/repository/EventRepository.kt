package learn.jamalarjuna.dicodingsubmision1.model.repository

import learn.jamalarjuna.dicodingsubmision1.model.network.APIServices

class EventRepository(private val apiService: APIServices) {

    suspend fun getActiveEvents() =
        apiService.getEvents(1).listEvents

    suspend fun getFinishedEvents() =
        apiService.getEvents(0).listEvents

    suspend fun getDetailEvent(id: Int) =
        apiService.getDetailEvent(id).event
}