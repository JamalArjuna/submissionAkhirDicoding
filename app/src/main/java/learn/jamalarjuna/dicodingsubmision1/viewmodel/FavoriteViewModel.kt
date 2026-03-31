package learn.jamalarjuna.dicodingsubmision1.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import learn.jamalarjuna.dicodingsubmision1.model.FavoriteEvent
import learn.jamalarjuna.dicodingsubmision1.model.repository.FavoriteEventRepository

class FavoriteViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = FavoriteEventRepository(application)
    val favorites: LiveData<List<FavoriteEvent>> = repository.getAllFavorites()

    fun addFavorite(event: FavoriteEvent) = viewModelScope.launch {
        repository.insertFavorite(event)
    }

    fun removeFavorite(event: FavoriteEvent) = viewModelScope.launch {
        repository.deleteFavorite(event)
    }

    fun getFavoriteById(id: String, callback: (FavoriteEvent?) -> Unit) = viewModelScope.launch {
        callback(repository.getFavoriteById(id))
    }
}
