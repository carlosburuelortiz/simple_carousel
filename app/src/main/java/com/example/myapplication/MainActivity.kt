package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import com.example.myapplication.databinding.MainActivityBinding

class MainActivity : AppCompatActivity() {

    private val binding by lazy {
        MainActivityBinding.inflate(layoutInflater)
    }

    private val carouselAdapter by lazy {
        CarouselAdapter(
            (0..4).map { "Page $it" }
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initWindowInsets()

        initCarousel()
    }

    private fun initWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(
            binding.root
        ) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(0, bars.top, 0, bars.bottom)
            insets
        }
    }

    private fun initCarousel() = binding.viewpager2.run {
        adapter = carouselAdapter

        clipToPadding = false
        clipChildren = false
        offscreenPageLimit = 1

        val recyclerView = getChildAt(0) as RecyclerView
        recyclerView.overScrollMode = RecyclerView.OVER_SCROLL_NEVER

        val pageMarginPx = dpToPx(12)
        val offsetPx = dpToPx(4)

        val transformer = CompositePageTransformer().apply {
            addTransformer(MarginPageTransformer(pageMarginPx))
            addTransformer { page, position ->
                page.translationX = -offsetPx * position
            }
        }

        setPageTransformer(transformer)
    }

    private fun dpToPx(dp: Int): Int {
        return (dp * resources.displayMetrics.density).toInt()
    }
}
