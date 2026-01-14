package com.yunboy.mediaplayer.repository

import com.yunboy.mediaplayer.datamodel.Section
import com.yunboy.mediaplayer.network.NetworkApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import javax.inject.Inject

class HomeRepository @Inject constructor(private val networkApi: NetworkApi) {

    suspend fun getHomeSections(): List<Section> = withContext(Dispatchers.IO) {
        delay(3000)
        networkApi.getHomeFeed().execute().body() ?: listOf()
    }
}