package learn.jamalarjuna.dicodingsubmision1

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.HtmlCompat
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import learn.jamalarjuna.dicodingsubmision1.viewmodel.EventViewModel
import learn.jamalarjuna.dicodingsubmision1.viewmodel.FavoriteViewModel

class DetailActivity : AppCompatActivity() {

    private lateinit var viewModel: EventViewModel
    private val favoriteViewModel: FavoriteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Accept EVENT_ID as either Int extra or String extra.
        // Build a string id for favorite checks and parse an int id for fetching details.
        val eventIdString = intent.getStringExtra("EVENT_ID")
            ?: intent.getIntExtra("EVENT_ID", 0).toString()
        val idForFetch = eventIdString.toIntOrNull() ?: 0

        viewModel = ViewModelProvider(this)[EventViewModel::class.java]

        val image = findViewById<ImageView>(R.id.imgDetail)
        val name = findViewById<TextView>(R.id.tvName)
        val owner = findViewById<TextView>(R.id.tvOwner)
        val time = findViewById<TextView>(R.id.tvTime)
        val quota = findViewById<TextView>(R.id.tvQuota)
        val desc = findViewById<TextView>(R.id.tvDesc)
        val btn = findViewById<Button>(R.id.btnLink)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val btnFavorite = findViewById<ImageView>(R.id.btnFavorite)

        var isFavorite = false
        var currentEvent: learn.jamalarjuna.dicodingsubmision1.model.Event? = null
        val eventId = eventIdString

        favoriteViewModel.favorites.observe(this) { favs ->
            isFavorite = favs.any { it.id == eventId }
            btnFavorite.setImageResource(
                if (isFavorite) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off
            )
        }

        viewModel.getDetailEvent(idForFetch)

        viewModel.detailEvent.observe(this) { event ->

            name.text = event.name
            owner.text = event.ownerName
            time.text = event.beginTime
            quota.text = "Sisa: ${event.quota - event.registrants}"
            desc.text = HtmlCompat.fromHtml(
                event.description,
                HtmlCompat.FROM_HTML_MODE_LEGACY
            )

            Glide.with(this)
                .load(event.mediaCover)
                .into(image)

            btn.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(event.link))
                startActivity(intent)
            }

            currentEvent = event
        }

        btnFavorite.setOnClickListener {
            currentEvent?.let { event ->
                if (isFavorite) favoriteViewModel.removeFavorite(event.toFavoriteEvent())
                else favoriteViewModel.addFavorite(event.toFavoriteEvent())
            }
        }

        viewModel.isLoading.observe(this) {
            progressBar.visibility = if (it) View.VISIBLE else View.GONE
        }
    }
}