package com.mangcepdev.mvvmtutorial.repository

import com.mangcepdev.mvvmtutorial.service.MovieApiService

class MovieRepository(private val apiService: MovieApiService) {
    suspend fun getPopularMovies(apiKey: String) = apiService.getPopularMovies(apiKey)
}