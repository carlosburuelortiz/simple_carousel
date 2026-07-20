package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.CarouselItemBinding

class CarouselAdapter(
    private val contentList: List<String>,
) : RecyclerView.Adapter<CarouselViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CarouselViewHolder = CarouselViewHolder(
        CarouselItemBinding.inflate(
            /* inflater = */ LayoutInflater.from(parent.context),
            /* parent = */ parent,
            /* attachToParent = */ false,
        )
    )

    override fun onBindViewHolder(
        holder: CarouselViewHolder,
        position: Int
    ) {
        holder.bind(contentList.getOrNull(position).orEmpty())
    }

    override fun getItemCount(): Int = contentList.size
}
