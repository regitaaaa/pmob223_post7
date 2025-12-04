package com.regita.a223_post7

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.regita.a223_post7.databinding.ActivityBookDetailBinding

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarDetail)
        supportActionBar?.title = "Book Detail"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Menerima data dari Intent
        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val pages = intent.getIntExtra("pages", 0)

        // Menerima URL cover
        val cover = intent.getStringExtra("cover")

        // Menampilkan data ke UI
        binding.tvTitleDetail.text = title
        binding.tvOriginalTitleDetail.text = originalTitle
        binding.tvOriginalTitleDetail.visibility =
            if (originalTitle.isNullOrEmpty()) View.GONE else View.VISIBLE

        binding.tvReleaseDateDetail.text = releaseDate ?: ""
        binding.tvDescription.text = description ?: ""
        binding.tvPages.text = "Pages: $pages"

        // === PERBAIKAN DILAKUKAN DI SINI ===
        // Memuat gambar cover menggunakan Glide
        if (!cover.isNullOrEmpty()) {
            // Jika URL cover tidak kosong, muat menggunakan Glide
            Glide.with(this)
                .load(cover)
                .placeholder(R.drawable.ic_book_placeholder)
                .error(R.drawable.ic_book_placeholder) // Tambahkan error handler
                .into(binding.imgCoverBig)
        } else {
            // Jika URL cover null atau kosong, tampilkan placeholder gambar lokal
            binding.imgCoverBig.setImageResource(R.drawable.ic_book_placeholder)
        }
        // ===================================
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
