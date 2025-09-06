package com.mangcepdev.mvvmtutorial.model

data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    val poster_path: String?,
) {
    companion object {
        const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"
    }

    val fullPosterPath: String
        get() = if (poster_path != null) "$IMAGE_BASE_URL$poster_path" else ""
}

data class MovieResponse(
    val results: List<Movie>
)
