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
import com.example.mvvmprojectpart_02.model.BrandModel

class BrandAdapter (val items: List<BrandModel>) :
    RecyclerView.Adapter<BrandAdapter.ViewHolder>() {

    private var selectedPosition= -1
    private var lastSelectedPosition= -1
    private lateinit var context: Context

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BrandAdapter.ViewHolder {

        context= parent.context
        val binding= ViewholderBrandBinding.inflate(
            LayoutInflater.from(context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BrandAdapter.ViewHolder, position: Int) {
        val item= items[position]
        holder.binding.brandName.text= item.title

        Glide.with(holder.itemView)
            .load(item.picUrl)
            .into(holder.binding.brandImg)

        holder.binding.root.setOnClickListener {
            lastSelectedPosition= selectedPosition
            selectedPosition= position
            notifyItemChanged(lastSelectedPosition)
            notifyItemChanged(selectedPosition)
        }

        holder.binding.brandName.setTextColor(
            context.resources.getColor(R.color.white))

        if(selectedPosition==position){
            holder.binding.brandImg.setBackgroundResource(0)
            holder.binding.mailLayout.setBackgroundResource(R.drawable.purple_button_bg)
            ImageViewCompat.setImageTintList(
                holder.binding.brandImg, ColorStateList.valueOf(
                    context.resources.getColor(R.color.white)
                )
            )

            holder.binding.brandName.visibility= View.VISIBLE

        }else{
            holder.binding.brandImg.setBackgroundResource(R.drawable.grey_bg)
            holder.binding.mailLayout.setBackgroundResource(0)
            ImageViewCompat.setImageTintList(
                holder.binding.brandImg, ColorStateList.valueOf(
                    context.resources.getColor(R.color.black)
                )
            )

            holder.binding.brandName.visibility= View.GONE
        }

    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(val binding: ViewholderBrandBinding):
        RecyclerView.ViewHolder(binding.root){

    }
}