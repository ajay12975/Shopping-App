package com.example.mvvmprojectpart_02.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.mvvmprojectpart_02.activity.DetailActivity
import com.example.mvvmprojectpart_02.databinding.ViewholderRecommendedBinding
import com.example.mvvmprojectpart_02.model.ItemsModel

class PopularAdapter (val items: List<ItemsModel>) :
    RecyclerView.Adapter<PopularAdapter.ViewHolder>() {

        private var context: Context? = null


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PopularAdapter.ViewHolder {
        context= parent.context
        val binding=
            ViewholderRecommendedBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PopularAdapter.ViewHolder, position: Int) {
        holder.binding.titleTxt.text= items[position].title
        holder.binding.priceTxt.text= "$" + items[position].price.toString()
        holder.binding.ratingTxt.text= items[position].rating.toString()

        val requestOptions = RequestOptions().fitCenter()

        Glide.with(holder.itemView.context)
            .load(items[position].picUrl[0])
            .apply(requestOptions)
            .into(holder.binding.pic)

        holder.itemView.setOnClickListener {
            val intent= Intent(context, DetailActivity::class.java)
            intent.putExtra("object", items[position])
            holder.itemView.context.startActivity(intent)
        }


    }

    override fun getItemCount(): Int = items.size


    class ViewHolder (val binding: ViewholderRecommendedBinding):
        RecyclerView.ViewHolder(binding.root)
}