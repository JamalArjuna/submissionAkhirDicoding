package learn.jamalarjuna.dicodingsubmision1.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_event")
data class FavoriteEvent(
    @PrimaryKey val id: String,
    val name: String,
    val date: String?,
    val location: String?,
    val imageUrl: String?,
    val description: String?
)
