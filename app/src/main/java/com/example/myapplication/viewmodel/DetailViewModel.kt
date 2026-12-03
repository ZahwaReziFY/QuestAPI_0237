package com.example.myapplication.viewmodel

import com.example.myapplication.modeldata.DataSiswa


sealed interface StatusUIDetail {
    data class Success(val satuSiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel {
}