package com.example.zd3_2_nabrodovna.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.zd3_2_nabrodovna.R
import com.example.zd3_2_nabrodovna.data.Movie
import com.example.zd3_2_nabrodovna.data.MovieChannel
import com.example.zd3_2_nabrodovna.data.MovieRepository
import com.example.zd3_2_nabrodovna.data.MovieRepository.LoadMoviesResult
import com.example.zd3_2_nabrodovna.network.OmdbApiService
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ChannelsActivity : AppCompatActivity() {
    private lateinit var searchInput: EditText
    private lateinit var statusText: TextView
    private lateinit var loadingIndicator: ProgressBar
    private lateinit var retryButton: MaterialButton
    private lateinit var detailContainer: FrameLayout
    private lateinit var adapter: MovieAdapter

    private lateinit var repository: MovieRepository

    private var currentChannel: MovieChannel = MovieChannel.ACTION
    private var loadedMovies: List<Movie> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_channels)

        repository = MovieRepository(
            api = Retrofit.Builder()
                .baseUrl("https://www.omdbapi.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(OmdbApiService::class.java),
            apiKey = getString(R.string.omdb_api_key)
        )

        val recyclerView = findViewById<RecyclerView>(R.id.moviesRecyclerView)
        searchInput = findViewById(R.id.searchInput)
        statusText = findViewById(R.id.statusText)
        loadingIndicator = findViewById(R.id.loadingIndicator)
        retryButton = findViewById(R.id.retryButton)
        detailContainer = findViewById(R.id.detailContainer)

        adapter = MovieAdapter(onMovieClicked = ::showMovieDetails)
        recyclerView.layoutManager = GridLayoutManager(this, 3)
        recyclerView.adapter = adapter

        bindChannelButtons()
        bindSearch()

        retryButton.setOnClickListener { loadChannel(currentChannel) }
        loadChannel(currentChannel)
    }

    override fun onBackPressed() {
        if (detailContainer.visibility == View.VISIBLE) {
            closeDetails()
            return
        }
        super.onBackPressed()
    }

    fun closeDetails() {
        supportFragmentManager.popBackStack()
        detailContainer.visibility = View.GONE
    }

    private fun bindChannelButtons() {
        val buttons = mapOf(
            MovieChannel.ACTION to findViewById<MaterialButton>(R.id.actionButton),
            MovieChannel.COMEDY to findViewById<MaterialButton>(R.id.comedyButton),
            MovieChannel.SCI_FI to findViewById<MaterialButton>(R.id.scifiButton),
            MovieChannel.DRAMA to findViewById<MaterialButton>(R.id.dramaButton)
        )

        buttons.forEach { (channel, button) ->
            button.setOnClickListener {
                currentChannel = channel
                updateSelectedChannel(buttons)
                loadChannel(channel)
            }
        }

        updateSelectedChannel(buttons)
    }

    private fun updateSelectedChannel(buttons: Map<MovieChannel, MaterialButton>) {
        buttons.forEach { (channel, button) ->
            val backgroundColor = if (channel == currentChannel) {
                ContextCompat.getColor(this, R.color.accent_dark)
            } else {
                ContextCompat.getColor(this, android.R.color.transparent)
            }
            button.setBackgroundColor(backgroundColor)
        }
    }

    private fun bindSearch() {
        searchInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit

            override fun afterTextChanged(s: Editable?) {
                applyFilter(s?.toString().orEmpty())
            }
        })
    }

    private fun loadChannel(channel: MovieChannel) {
        statusText.text = getString(R.string.loading_movies)
        statusText.visibility = View.VISIBLE
        loadingIndicator.visibility = View.VISIBLE
        retryButton.visibility = View.GONE
        adapter.submitList(emptyList())

        lifecycleScope.launch {
            when (val result = repository.loadChannelMovies(channel)) {
                is LoadMoviesResult.Error -> {
                    loadedMovies = emptyList()
                    loadingIndicator.visibility = View.GONE
                    statusText.text = result.message
                    retryButton.visibility = View.VISIBLE
                }

                is LoadMoviesResult.Success -> {
                    loadingIndicator.visibility = View.GONE
                    loadedMovies = result.movies
                    applyFilter(searchInput.text?.toString().orEmpty())
                }
            }
        }
    }

    private fun applyFilter(query: String) {
        val filteredMovies = loadedMovies.filter {
            it.title.contains(query, ignoreCase = true)
        }
        adapter.submitList(filteredMovies)
        statusText.visibility = if (filteredMovies.isEmpty()) View.VISIBLE else View.GONE
        if (filteredMovies.isEmpty()) {
            statusText.text = getString(R.string.search_empty)
        }
    }

    private fun showMovieDetails(movie: Movie) {
        detailContainer.visibility = View.VISIBLE
        supportFragmentManager.beginTransaction()
            .replace(R.id.detailContainer, MovieDetailsFragment.newInstance(movie))
            .addToBackStack(movie.imdbId)
            .commit()
    }
}
