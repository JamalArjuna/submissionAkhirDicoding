package learn.jamalarjuna.dicodingsubmision1.model

data class EventResponse(
    val error: Boolean,
    val message: String,
    val listEvents: List<Event>
)
