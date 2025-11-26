package com.learningwithkelvin.senjacoffe.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.learningwithkelvin.senjacoffe.domain.BannerModel
import com.learningwithkelvin.senjacoffe.domain.CategoryModel
import com.learningwithkelvin.senjacoffe.domain.ItemsModel
import com.learningwithkelvin.senjacoffe.repository.MainRepository

class MainViewModel: ViewModel() {
    private val repository = MainRepository()

    fun loadBanner(): LiveData<MutableList<BannerModel>> {
        return repository.loadBanner()
    }

    fun loadCategory(): LiveData<MutableList<CategoryModel>> {
        return repository.loadCategory()
    }

    fun loadPopular(): LiveData<MutableList<ItemsModel>> {
        return repository.loadPopular()
    }
}