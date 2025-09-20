package com.example.flixster


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.flixster.R

class MovieAdapter(
    private val movies: List<Movie>,
): RecyclerView.Adapter<MovieAdapter.ViewHolder>(){
    inner class ViewHolder(val v: View) : RecyclerView.ViewHolder(v) {
        val thumbnail: ImageView = v.findViewById(R.id.thumbnail)
        val title: TextView = v.findViewById(R.id.title)
        val synopsis: TextView = v.findViewById(R.id.synopsis)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.movie, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val movie = movies[position]
        holder.title.text = movie.title
        holder.synopsis.text = movie.overview
        Glide.with(holder.v).load(movie.fullPosterUrl()).into(holder.thumbnail)

    }
    override fun getItemCount() = movies.size
}
