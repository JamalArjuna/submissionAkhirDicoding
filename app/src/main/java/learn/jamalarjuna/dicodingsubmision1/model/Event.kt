package learn.jamalarjuna.dicodingsubmision1.model

data class Event(
    val id: Int,
    val name: String,
    val imageLogo: String,
    val mediaCover: String,
    val ownerName: String,
    val beginTime: String,
    val quota: Int,
    val registrants: Int,
    val description: String,
    val link: String
)
