package learn.jamalarjuna.dicodingsubmision1.model.repository

import android.content.Context
import androidx.lifecycle.LiveData
import learn.jamalarjuna.dicodingsubmision1.model.AppDatabase
import learn.jamalarjuna.dicodingsubmision1.model.FavoriteEvent

class FavoriteEventRepository(context: Context) {
    private val favoriteEventDao = AppDatabase.Companion.getDatabase(context).favoriteEventDao()

    fun getAllFavorites(): LiveData<List<FavoriteEvent>> = favoriteEventDao.getAllFavorites()

    suspend fun insertFavorite(event: FavoriteEvent) = favoriteEventDao.insertFavorite(event)

    suspend fun deleteFavorite(event: FavoriteEvent) = favoriteEventDao.deleteFavorite(event)

    suspend fun getFavoriteById(id: String): FavoriteEvent? = favoriteEventDao.getFavoriteById(id)
}