package learn.jamalarjuna.dicodingsubmision1

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar

import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import learn.jamalarjuna.dicodingsubmision1.viewmodel.EventViewModel
import learn.jamalarjuna.dicodingsubmision1.viewmodel.FavoriteViewModel
import kotlin.jvm.java

class FinishedFragment : Fragment() {

    private lateinit var viewModel: EventViewModel
    private val favoriteViewModel: FavoriteViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_finished, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[EventViewModel::class.java]

        val progressBar = view.findViewById<ProgressBar>(R.id.progressBar)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView) // ✅ FIX

        val adapter = EventAdapter(
            events = emptyList(),
            onItemClick = { event ->
                val intent = Intent(requireContext(), DetailActivity::class.java)
                intent.putExtra("EVENT_ID", event.id)
                startActivity(intent)
            },
            onFavoriteClick = { event, add ->
                if (add) favoriteViewModel.addFavorite(event)
                else favoriteViewModel.removeFavorite(event)
            }
        )

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        viewModel.getFinishedEvents()

        viewModel.finishedEvents.observe(viewLifecycleOwner) {
            adapter.updateEvents(it)
        }

        favoriteViewModel.favorites.observe(viewLifecycleOwner) { favs ->
            adapter.setFavoriteIds(favs.map { it.id }.toSet())
        }

        viewModel.isLoading.observe(viewLifecycleOwner) {
            progressBar.visibility = if (it) View.VISIBLE else View.GONE
        }
    }
}