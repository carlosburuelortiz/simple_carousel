package com.example.myapplication

import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.CarouselItemBinding

class CarouselViewHolder(
    private val binding: CarouselItemBinding,
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(content: String) = binding.run {
        oneTextView.text = content
        twoTextView.text = content
        threeTextView.text = content
    }
}
