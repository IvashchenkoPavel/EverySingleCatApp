package com.example.everysinglecatapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [CatEntity::class], version = 1)
abstract class CatDb : RoomDatabase() {

    abstract val catDao: CatDao

    companion object {

        @Volatile
        private var INSTANCE: CatDb? = null

        fun getInstance(context: Context): CatDb {
            return INSTANCE ?: synchronized(this) {
                return INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    CatDb::class.java,
                    "cat_database"
                ).build().also { INSTANCE = it }
            }
        }

    }

}