package com.dbug.apihitproject.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.dbug.apihitproject.databinding.ItemsHomeBinding
import com.dbug.apihitproject.models.Post

class HomeAdapter(private val list : MutableList<Post>) :Adapter<HomeAdapter.HomeHolder>(){

    inner class HomeHolder(private val binding:ItemsHomeBinding): ViewHolder(binding.root){
        fun bind(pos:Int){
            binding.apply {
                val data = list[pos]
                tvUser.text = data.id.toString()
                tvHeading.text = data.title
                tvDescription.text = data.body
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HomeHolder {
        return HomeHolder(ItemsHomeBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun getItemCount(): Int {
      return list.size
    }

    override fun onBindViewHolder(holder: HomeHolder, position: Int) {
       holder.bind(position)
    }
}