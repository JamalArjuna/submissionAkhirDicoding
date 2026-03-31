package learn.jamalarjuna.dicodingsubmision1.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import learn.jamalarjuna.dicodingsubmision1.model.Event
import learn.jamalarjuna.dicodingsubmision1.model.network.APIConfig
import learn.jamalarjuna.dicodingsubmision1.model.repository.EventRepository

class EventViewModel : ViewModel() {

    private val repo = EventRepository(APIConfig.getApiService())

    val activeEvents = MutableLiveData<List<Event>>()
    val finishedEvents = MutableLiveData<List<Event>>()
    val detailEvent = MutableLiveData<Event>()
    val isLoading = MutableLiveData<Boolean>()

    fun getActiveEvents() {
        viewModelScope.launch {
            isLoading.value = true
            activeEvents.value = repo.getActiveEvents()
            isLoading.value = false
        }
    }

    fun getFinishedEvents() {
        viewModelScope.launch {
            isLoading.value = true
            finishedEvents.value = repo.getFinishedEvents()
            isLoading.value = false
        }
    }

    fun getDetailEvent(id: Int) {
        viewModelScope.launch {
            isLoading.value = true
            detailEvent.value = repo.getDetailEvent(id)
            isLoading.value = false
        }
    }
}