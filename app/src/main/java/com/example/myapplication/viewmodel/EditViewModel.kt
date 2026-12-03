package com.example.myapplication.viewmodel

class EditViewModel(savedStateHandle: SavedStateHandle,private val repositoryDataSiswa: RepositoryDataSiswa): ViewModel() {
    var uiStateSiswa by mutableStateOf( value = UIStateSiswa())
        private set