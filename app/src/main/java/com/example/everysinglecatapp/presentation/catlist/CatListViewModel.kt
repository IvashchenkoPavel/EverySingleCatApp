package com.example.everysinglecatapp.presentation.catlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.cachedIn
import androidx.paging.map
import com.example.everysinglecatapp.data.local.CatEntity
import com.example.everysinglecatapp.data.toCat
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.map
import javax.inject.Inject


@HiltViewModel
class CatListViewModel @Inject constructor(
    pager: Pager<Int, CatEntity>
) : ViewModel() {

    val catPagingFlow = pager.flow
        .map { it.map { catEntity -> catEntity.toCat() } }
        .cachedIn(viewModelScope)

}