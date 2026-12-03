package com.example.myapplication.viewmodel

import com.example.myapplication.modeldata.DataSiswa


sealed interface StatusUIDetail {
    data class Success(val satuSiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel(savedStateHandle: SavedStateHandle,private val repositoryDataSiswa: RepositoryDataSiswa):ViewModel() {

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var statusUIDetail:StatusUIDetail by mutableStateOf( StatusUIDetail.Loading)
        private set

    init {
        getSatuSiswa()
    }