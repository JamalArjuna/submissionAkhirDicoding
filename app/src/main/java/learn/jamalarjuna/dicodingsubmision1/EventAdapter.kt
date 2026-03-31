package learn.jamalarjuna.dicodingsubmision1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import learn.jamalarjuna.dicodingsubmision1.model.Event
import learn.jamalarjuna.dicodingsubmision1.model.FavoriteEvent

class EventAdapter(
    private var events: List<Any>,
    private val onItemClick: (FavoriteEvent) -> Unit,
    private val onFavoriteClick: (FavoriteEvent, Boolean) -> Unit,
    private var favoriteIds: Set<String> = emptySet()
) : RecyclerView.Adapter<EventAdapter.ViewHolder>() {

    class ViewHolder(val view: View) : RecyclerView.ViewHolder(view)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_event, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val event = events[position]
        val title = holder.view.findViewById<TextView>(R.id.tvTitle)
        val image = holder.view.findViewById<ImageView>(R.id.imgEvent)
        val btnFavorite = holder.view.findViewById<ImageView>(R.id.btnFavorite)
        when (event) {
            is Event -> {
                title.text = event.name
                Glide.with(holder.view.context)
                    .load(event.imageLogo)
                    .into(image)
                // Event.id is Int, favoriteIds holds String ids, compare as strings
                val isFavorite = favoriteIds.contains(event.id.toString())
                btnFavorite.setImageResource(
                    if (isFavorite) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off
                )
                btnFavorite.setOnClickListener {
                    onFavoriteClick(event.toFavoriteEvent(), !isFavorite)
                }
                holder.view.setOnClickListener { onItemClick(event.toFavoriteEvent()) }
            }
            is FavoriteEvent -> {
                title.text = event.name
                Glide.with(holder.view.context)
                    .load(event.imageUrl)
                    .into(image)
                btnFavorite.setImageResource(android.R.drawable.btn_star_big_on)
                btnFavorite.setOnClickListener {
                    onFavoriteClick(event, false)
                }
                holder.view.setOnClickListener { onItemClick(event) }
            }
        }
    }

    override fun getItemCount() = events.size

    fun updateEvents(newEvents: List<Any>) {
        events = newEvents
        notifyDataSetChanged()
    }

    fun setFavoriteIds(ids: Set<String>) {
        favoriteIds = ids
        notifyDataSetChanged()
    }
}

fun Event.toFavoriteEvent(): FavoriteEvent = FavoriteEvent(
    id = this.id.toString(),
    name = this.name,
    date = this.beginTime,
    location = this.ownerName,
    imageUrl = this.imageLogo,
    description = this.description
)
