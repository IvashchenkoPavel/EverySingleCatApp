package com.example.everysinglecatapp.data.local

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface CatDao {

    @Upsert
    suspend fun upsertAll(list: List<CatEntity>)

    @Query("SELECT * FROM cats")
    fun pagingSource(): PagingSource<Int, CatEntity>

    @Query("DELETE FROM cats")
    suspend fun clearAll()

}