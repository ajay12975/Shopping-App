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
import com.example.mvvmprojectpart_02.databinding.ViewholderSizeBinding
import com.example.mvvmprojectpart_02.model.BrandModel

class SizeAdapter (val items: List<String>) :
    RecyclerView.Adapter<SizeAdapter.ViewHolder>() {

    private var selectedPosition= -1
    private var lastSelectedPosition= -1
    private lateinit var context: Context

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SizeAdapter.ViewHolder {

        context= parent.context
        val binding= ViewholderSizeBinding.inflate(
            LayoutInflater.from(context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SizeAdapter.ViewHolder, position: Int) {

        holder.binding.sizeTxt.text= items[position]


        holder.binding.root.setOnClickListener {
            lastSelectedPosition= selectedPosition
            selectedPosition= position
            notifyItemChanged(lastSelectedPosition)
            notifyItemChanged(selectedPosition)
        }

        if(selectedPosition==position){
            holder.binding.sizeLayout.setBackgroundResource(R.drawable.grey_bg_selected)
            holder.binding.sizeTxt.setTextColor(context.resources.getColor(R.color.purple))

        }else{
            holder.binding.sizeLayout.setBackgroundResource(R.drawable.grey_bg)
            holder.binding.sizeTxt.setTextColor(context.resources.getColor(R.color.black))
        }

    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(val binding: ViewholderSizeBinding):
        RecyclerView.ViewHolder(binding.root)
}