package com.spotifyclone.ios.data.remote.api

import com.spotifyclone.ios.data.remote.dto.SearchResponse
import com.spotifyclone.ios.data.remote.dto.VideoDetailsResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface InvidiousApi {
    @GET("api/v1/search")
    suspend fun searchVideos(
        @Query("q") query: String,
        @Query("page") page: Int = 1,
        @Query("type") type: String = "video"
    ): List<SearchResponse>

    @GET("api/v1/videos/{id}")
    suspend fun getVideoDetails(
        @Path("id") videoId: String
    ): VideoDetailsResponse
}
