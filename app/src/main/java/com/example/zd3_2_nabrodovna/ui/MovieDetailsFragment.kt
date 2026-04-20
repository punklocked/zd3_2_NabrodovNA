package com.example.zd3_2_nabrodovna.ui

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.zd3_2_nabrodovna.R
import com.example.zd3_2_nabrodovna.data.Movie
import com.google.android.material.button.MaterialButton

class MovieDetailsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_movie_details, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val movie = arguments?.readMovie() ?: return

        val titleTextView = view.findViewById<TextView>(R.id.detailTitleTextView)
        val subtitleTextView = view.findViewById<TextView>(R.id.detailSubtitleTextView)
        val plotTextView = view.findViewById<TextView>(R.id.detailPlotTextView)
        val infoTextView = view.findViewById<TextView>(R.id.detailInfoTextView)
        val posterImageView = view.findViewById<ImageView>(R.id.detailPosterImageView)
        val closeButton = view.findViewById<MaterialButton>(R.id.closeButton)

        titleTextView.text = movie.title
        subtitleTextView.text = getString(
            R.string.rating_template,
            movie.imdbRating.ifBlank { getString(R.string.movie_not_available) }
        )
        plotTextView.text = movie.plot.ifBlank { getString(R.string.movie_not_available) }
        infoTextView.text = buildString {
            append(movie.year.ifBlank { getString(R.string.movie_not_available) })
            append("\n")
            append(movie.genre.ifBlank { getString(R.string.movie_not_available) })
            append("\n")
            append(movie.director.ifBlank { getString(R.string.movie_not_available) })
            append("\n")
            append(movie.actors.ifBlank { getString(R.string.movie_not_available) })
        }

        Glide.with(this)
            .load(movie.posterUrl.takeUnless { it == "N/A" })
            .centerCrop()
            .into(posterImageView)

        closeButton.requestFocus()
        closeButton.setOnClickListener {
            (activity as? ChannelsActivity)?.closeDetails()
        }
    }

    private fun Bundle.readMovie(): Movie? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            getSerializable(ARG_MOVIE, Movie::class.java)
        } else {
            @Suppress("DEPRECATION")
            getSerializable(ARG_MOVIE) as? Movie
        }
    }

    companion object {
        private const val ARG_MOVIE = "movie"

        fun newInstance(movie: Movie): MovieDetailsFragment {
            return MovieDetailsFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(ARG_MOVIE, movie)
                }
            }
        }
    }
}
