package learn.jamalarjuna.dicodingsubmision1

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import learn.jamalarjuna.dicodingsubmision1.model.FavoriteEvent
import learn.jamalarjuna.dicodingsubmision1.viewmodel.FavoriteViewModel

class FavoritesFragment : Fragment() {
    private lateinit var favoriteViewModel: FavoriteViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: EventAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        favoriteViewModel = ViewModelProvider(this)[FavoriteViewModel::class.java]
        val view = inflater.inflate(R.layout.fragment_favorite, container, false)
        recyclerView = view.findViewById(R.id.recyclerViewFavorite)
        recyclerView.layoutManager = LinearLayoutManager(context)
        adapter = EventAdapter(
            emptyList(),
            onItemClick = { event: FavoriteEvent ->
                val intent = Intent(requireContext(), DetailActivity::class.java)
                intent.putExtra("EVENT_ID", event.id)
                startActivity(intent)
            },
            onFavoriteClick = { event: FavoriteEvent, shouldAdd: Boolean ->
                // shouldAdd == true -> add favorite; false -> remove favorite
                if (shouldAdd) {
                    favoriteViewModel.addFavorite(event)
                } else {
                    favoriteViewModel.removeFavorite(event)
                }
            },
            favoriteIds = emptySet()
        )
        recyclerView.adapter = adapter
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        favoriteViewModel.favorites.observe(viewLifecycleOwner, Observer { favorites ->
            // adapter.updateEvents expects List<Any>, so convert the list
            adapter.updateEvents(favorites.map { it as Any })
            // also update favoriteIds so the adapter shows the star states correctly
            adapter.setFavoriteIds(favorites.map { it.id }.toSet())
        })
    }
}
