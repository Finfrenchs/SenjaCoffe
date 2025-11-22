package com.learningwithkelvin.senjacoffe.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.learningwithkelvin.senjacoffe.domain.BannerModel
import com.learningwithkelvin.senjacoffe.repository.MainRepository

class MainViewModel: ViewModel() {
    private val repository = MainRepository()

    fun loadBanner(): LiveData<MutableList<BannerModel>> {
        return repository.loadBanner()
    }
}