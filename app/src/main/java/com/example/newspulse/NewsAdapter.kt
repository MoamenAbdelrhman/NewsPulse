package com.example.newspulse

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.app.ShareCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.newspulse.databinding.ArticleListItemBinding
import androidx.core.net.toUri

class NewsAdapter( private val articles: List<Article>) :
    RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val binding = ArticleListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        Log.d("trace", "Link: ${articles[position].urlToImage} ")

        val context = holder.itemView.context
        val article = articles[position]
        
        holder.binding.articleText.text = article.title
        
        Glide
            .with(holder.binding.articleImage.context)
            .load(article.urlToImage)
            .error(R.drawable.broken_image)
            .transition(DrawableTransitionOptions.withCrossFade(1000))
            .into(holder.binding.articleImage)

        holder.binding.articleContainer.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, article.url?.toUri())
            context.startActivity(intent)
        }
        holder.binding.shareFab.setOnClickListener {
            ShareCompat
                .IntentBuilder(context)
                .setType("text/plain")
                .setChooserTitle("Share article with:")
                .setText(article.url)
                .startChooser()
        }
    }

    override fun getItemCount() = articles.size

    class NewsViewHolder(val binding: ArticleListItemBinding) :
        RecyclerView.ViewHolder(binding.root)
}
