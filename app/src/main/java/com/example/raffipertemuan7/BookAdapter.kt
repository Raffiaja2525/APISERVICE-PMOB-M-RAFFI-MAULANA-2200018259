package com.example.raffipertemuan7

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.example.raffipertemuan7.databinding.ItemBookBinding

class BookAdapter(private var list: List<Book>) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemBookBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.txtTitle.text = book.title
            binding.txtRelease.text = book.releaseDate

            // Tambahkan Glide untuk load cover
            Glide.with(binding.imgCover.context)
                .load(book.cover)
                .transform(RoundedCorners(20))
                .into(binding.imgCover)

            binding.root.setOnClickListener {
                val intent = Intent(binding.root.context, BookDetailActivity::class.java)
                intent.putExtra(BookDetailActivity.EXTRA_BOOK, book)
                binding.root.context.startActivity(intent)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size
}