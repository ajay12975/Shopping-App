package com.example.mvvmprojectpart_02.adapter

import android.content.Context
import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.ImageViewCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mvvmprojectpart_02.R
import com.example.mvvmprojectpart_02.databinding.ViewholderBrandBinding
import com.example.mvvmprojectpart_02.databinding.ViewholderColorBinding
import com.example.mvvmprojectpart_02.model.BrandModel

class ColorAdapter (val items: List<String>) :
    RecyclerView.Adapter<ColorAdapter.ViewHolder>() {

    private var selectedPosition= -1
    private var lastSelectedPosition= -1
    private lateinit var context: Context

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ColorAdapter.ViewHolder {

        context= parent.context
        val binding= ViewholderColorBinding.inflate(
            LayoutInflater.from(context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ColorAdapter.ViewHolder, position: Int) {

        Glide.with(holder.itemView)
            .load(items[position])
            .into(holder.binding.pic)

        holder.binding.root.setOnClickListener {
            lastSelectedPosition= selectedPosition
            selectedPosition= position
            notifyItemChanged(lastSelectedPosition)
            notifyItemChanged(selectedPosition)
        }

        if(selectedPosition==position){
            holder.binding.colorLayout.setBackgroundResource(R.drawable.grey_bg_selected)

        }else{
            holder.binding.colorLayout.setBackgroundResource(R.drawable.grey_bg)
        }

    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(val binding: ViewholderColorBinding):
        RecyclerView.ViewHolder(binding.root){

    }
}