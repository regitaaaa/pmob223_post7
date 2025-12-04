package com.regita.a223_post7

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.regita.a223_post7.R
import com.regita.a223_post7.databinding.ItemBookBinding

class BookAdapter(private val books: List<Book>) :
    RecyclerView.Adapter<BookAdapter.VH>() {

    inner class VH(val binding: ItemBookBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(book: Book) {
            binding.tvTitle.text = book.title
            binding.tvOriginalTitle.text = book.originalTitle ?: ""
            binding.tvOriginalTitle.visibility =
                if (book.originalTitle.isNullOrEmpty()) View.GONE else View.VISIBLE

            binding.tvReleaseDate.text = book.releaseDate ?: ""

            Glide.with(binding.root.context)
                .load(book.cover) // Menggunakan URL cover
                .placeholder(R.drawable.ic_book_placeholder)
                .error(R.drawable.ic_book_placeholder)
                .into(binding.imgCover)

            // Logika KLIK ITEM untuk pindah ke BookDetailActivity
            binding.root.setOnClickListener {
                val ctx = binding.root.context
                val i = Intent(ctx, BookDetailActivity::class.java).apply {
                    putExtra("title", book.title)
                    putExtra("originalTitle", book.originalTitle)
                    putExtra("releaseDate", book.releaseDate)
                    putExtra("description", book.description)
                    putExtra("pages", book.pages ?: 0)
                    putExtra("cover", book.cover) // Mengirim URL cover
                }
                ctx.startActivity(i)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(books[position])

    override fun getItemCount(): Int = books.size
}
