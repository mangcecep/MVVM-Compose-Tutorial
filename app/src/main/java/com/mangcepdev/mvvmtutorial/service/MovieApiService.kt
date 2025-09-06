package com.mangcepdev.mvvmtutorial.service

import com.mangcepdev.mvvmtutorial.model.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApiService {
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI4NmYwYjA1MGFmOWYyM2MwZjA0YzUxYjA5MWMxZjYxYyIsIm5iZiI6MTc1NzE2MTc4NS44MSwic3ViIjoiNjhiYzI5MzkxOTZjMTY0MTIzOThiNzI5Iiwic2NvcGVzIjpbImFwaV9yZWFkIl0sInZlcnNpb24iOjF9.PxKmuEKe4nIhaCCRfSoFkV78A9yuAWTZFVytlD-S0eI") apiKey: String
    ): MovieResponse
}