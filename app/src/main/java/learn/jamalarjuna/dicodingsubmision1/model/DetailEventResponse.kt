package learn.jamalarjuna.dicodingsubmision1.model

data class DetailEventResponse(
    val error: Boolean,
    val message: String,
    val event: Event
)
