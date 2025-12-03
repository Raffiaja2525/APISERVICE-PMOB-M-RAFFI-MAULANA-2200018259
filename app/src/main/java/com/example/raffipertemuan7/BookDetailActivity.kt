package com.example.raffipertemuan7

import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.raffipertemuan7.databinding.ActivityBookDetailBinding

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding

    companion object {
        const val EXTRA_BOOK = "extra_book"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val book = if (Build.VERSION.SDK_INT >= 33) {
            intent.getSerializableExtra(EXTRA_BOOK, Book::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra(EXTRA_BOOK) as? Book
        }

        if (book != null) {
            Glide.with(this)
                .load(book.cover)
                .into(binding.imgCover)

            binding.txtTitle.text = book.title

            if (book.originalTitle.isNullOrBlank()) {
                binding.txtOriginalTitle.visibility = View.GONE
            } else {
                binding.txtOriginalTitle.text = book.originalTitle
                binding.txtOriginalTitle.visibility = View.VISIBLE
            }

            binding.txtReleaseDate.text = book.releaseDate
            binding.txtDescription.text = book.description
            binding.txtPages.text = "${book.pages} pages"
        }
    }
}