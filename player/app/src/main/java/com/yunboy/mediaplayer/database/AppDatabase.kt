package com.yunboy.mediaplayer.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.yunboy.mediaplayer.datamodel.Album

@Database(entities = [Album::class], version = 1)
abstract class AppDatabase: RoomDatabase() {
    abstract fun databaseDao(): DatabaseDao
}