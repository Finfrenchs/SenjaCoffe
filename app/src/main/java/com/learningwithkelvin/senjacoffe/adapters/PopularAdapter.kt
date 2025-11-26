package com.learningwithkelvin.senjacoffe.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import android.content.Context
import android.os.Handler
import android.os.Looper
import com.bumptech.glide.Glide
import com.learningwithkelvin.senjacoffe.R
import com.learningwithkelvin.senjacoffe.databinding.ViewholderPopularBinding
import com.learningwithkelvin.senjacoffe.domain.ItemsModel

data class PopularAdapter(val items: MutableList<ItemsModel>):  RecyclerView.Adapter<PopularAdapter.ViewHolder>() {
    private lateinit var context: Context

    class ViewHolder(val binding: ViewholderPopularBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PopularAdapter.ViewHolder {
        context = parent.context
        val  binding= ViewholderPopularBinding.inflate(LayoutInflater.from(context),parent,false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PopularAdapter.ViewHolder, position: Int) {
        val  item = items[position]
        holder.binding.titleTxt.text = item.title
        holder.binding.pricetxt.text = "IDR" + item.price.toString()
        holder.binding.subtitleTxt.text = item.extra

        // Load image using Glide
        if (item.picUrl.isNotEmpty()) {
            Glide.with(context)
                .load(item.picUrl[0])
                .into(holder.binding.pic)
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }
}
