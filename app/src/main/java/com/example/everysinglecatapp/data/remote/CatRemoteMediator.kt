package com.example.everysinglecatapp.data.remote

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.example.everysinglecatapp.data.local.CatDb
import com.example.everysinglecatapp.data.local.CatEntity
import com.example.everysinglecatapp.data.toCatEntity
import retrofit2.HttpException
import java.io.IOException

@OptIn(ExperimentalPagingApi::class)
class CatRemoteMediator(
    private val catDb: CatDb,
    private val catApi: CatApi
) : RemoteMediator<Int, CatEntity>() {

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, CatEntity>
    ): MediatorResult {
        return try {
            val loadKey = when (loadType) {
                LoadType.REFRESH -> 1
                LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
                LoadType.APPEND -> {
                    val lastItem = state.lastItemOrNull()
                    if (lastItem == null) {
                        1
                    } else {
                        lastItem.id?.let {
                            (it / state.config.pageSize) + 1
                        }
                    }
                }
            }

            val cats = catApi.getAllCats(
                page = loadKey ?: 1,
                limit = state.config.pageSize
            )

            catDb.withTransaction {
                if (loadType == LoadType.REFRESH) {
                    catDb.catDao.clearAll()
                }
                val catEntities = cats.map { cat -> cat.toCatEntity() }
                catDb.catDao.upsertAll(catEntities)
            }

            MediatorResult.Success(
                endOfPaginationReached = cats.isEmpty()
            )

        } catch (e: IOException) {
            MediatorResult.Error(e)
        } catch (e: HttpException) {
            MediatorResult.Error(e)
        }
    }
}