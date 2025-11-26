package com.learningwithkelvin.senjacoffe.activities

import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.learningwithkelvin.senjacoffe.adapters.CategoryAdapter
import com.learningwithkelvin.senjacoffe.adapters.PopularAdapter
import com.learningwithkelvin.senjacoffe.databinding.ActivityMainBinding
import com.learningwithkelvin.senjacoffe.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel = MainViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initBanner()
        initCategory()
        initPopular()
    }

    private fun initPopular() {
        binding.apply {
            progressBarPopular.visibility = View.VISIBLE
            viewModel.loadPopular().observeForever {
                popularView.adapter = PopularAdapter(it)
                popularView.layoutManager =
                    LinearLayoutManager(this@MainActivity,
                        LinearLayoutManager.HORIZONTAL, false)
                progressBarPopular.visibility = View.GONE
            }
        }
    }

    private fun initCategory() {
        binding.apply {
            progressBarCategory.visibility = View.VISIBLE
            viewModel.loadCategory().observeForever {
                categoryView.adapter = CategoryAdapter(it)
                categoryView.layoutManager =
                    LinearLayoutManager(this@MainActivity,
                        LinearLayoutManager.HORIZONTAL, false)
                progressBarCategory.visibility = View.GONE
            }
        }
    }

    private fun initBanner() {
        binding.apply {
            progressBarBanner.visibility = View.VISIBLE
            viewModel.loadBanner().observeForever {
                Glide.with(banner.context)
                    .load(it[0].url)
                    .into(banner)
                progressBarBanner.visibility = View.GONE
            }
        }
    }
}