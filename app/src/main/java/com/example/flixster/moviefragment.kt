package com.example.flixster


import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.ContentLoadingProgressBar
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler
import com.google.gson.Gson
import okhttp3.Headers
import com.example.flixster.R

private const val  KEY= "a07e22bc18f5cb106bfe4cc1f83ad8ed"

class Moviefrag : Fragment(){
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, saved: Bundle?): View {
        val v = inflater.inflate(R.layout.movie_fragment, container, false)
        val rv = v.findViewById<RecyclerView>(R.id.lst)
        val progress = v.findViewById<ContentLoadingProgressBar>(R.id.progressBar)
        rv.layoutManager = LinearLayoutManager(v.context)
        fetchMovies(progress, rv)
        return v
    }
    private fun fetchMovies(progress: ContentLoadingProgressBar, rv: RecyclerView) {
        progress.show()
        val client = AsyncHttpClient()
        val url = "https://api.themoviedb.org/3/movie/now_playing?api_key=$KEY"

        client.get(url, object : JsonHttpResponseHandler() {
            override fun onSuccess(statusCode: Int, headers: Headers, json: JSON) {
                progress.hide()
                val results = json.jsonObject.getJSONArray("results")
                val gson = Gson()
                val items = mutableListOf<Movie>()
                for (i in 0 until results.length()) {
                    items += gson.fromJson(results.getJSONObject(i).toString(), Movie::class.java)
                }
                rv.adapter = MovieAdapter(items)
                Log.d("MoviesFragment", "Loaded ${items.size} movies")
            }

            override fun onFailure(statusCode: Int, headers: Headers?, response: String, t: Throwable?) {
                progress.hide()
                Log.e("MoviesFragment", "Fail $statusCode: $response", t)
            }
        })
    }
}