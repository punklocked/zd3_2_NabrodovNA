package com.example.zd3_2_nabrodovna.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.zd3_2_nabrodovna.R
import com.example.zd3_2_nabrodovna.data.Movie

class MovieAdapter(
    private val onMovieClicked: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {
    private val items = mutableListOf<Movie>()

    fun submitList(newItems: List<Movie>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_movie, parent, false)
        return MovieViewHolder(view, onMovieClicked)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class MovieViewHolder(
        itemView: View,
        private val onMovieClicked: (Movie) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {
        private val posterImageView: ImageView = itemView.findViewById(R.id.posterImageView)
        private val titleTextView: TextView = itemView.findViewById(R.id.titleTextView)
        private val metaTextView: TextView = itemView.findViewById(R.id.metaTextView)

        fun bind(movie: Movie) {
            titleTextView.text = movie.title
            metaTextView.text = itemView.context.getString(
                R.string.year_runtime_template,
                movie.year.ifBlank { itemView.context.getString(R.string.movie_not_available) },
                movie.runtime.ifBlank { itemView.context.getString(R.string.movie_not_available) }
            )

            Glide.with(itemView)
                .load(movie.posterUrl.takeUnless { it == "N/A" })
                .centerCrop()
                .into(posterImageView)

            itemView.setOnClickListener { onMovieClicked(movie) }
        }
    }
}
