package com.mangcepdev.mvvmtutorial.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mangcepdev.mvvmtutorial.model.Movie
import com.mangcepdev.mvvmtutorial.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieViewModel(private val repository: MovieRepository) : ViewModel() {
    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies

    fun getMovies() {
        viewModelScope.launch {
            try {
                val response = repository.getPopularMovies(apiKey = "86f0b050af9f23c0f04c51b091c1f61c")
                _movies.value = response.results
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

}