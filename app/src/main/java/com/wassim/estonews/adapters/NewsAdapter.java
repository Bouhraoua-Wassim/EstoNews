package com.wassim.estonews.adapters;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.wassim.estonews.R;
import com.wassim.estonews.models.Article;

import java.util.ArrayList;
import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.ViewHolder> {

    private List<Article> articleList;
    private List<Article> filteredList;

    public NewsAdapter(List<Article> articleList) {
        this.articleList = articleList;
        this.filteredList = new ArrayList<>(articleList);
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_article, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Article article = filteredList.get(position);

        holder.title.setText(article.getTitle());
        holder.body.setText(article.getBody());

        Glide.with(holder.itemView.getContext())
                .load(article.getImageUrl())
                .into(holder.image);

        holder.itemView.setOnClickListener(v -> {
            new AlertDialog.Builder(v.getContext())
                    .setTitle(article.getTitle())
                    .setMessage(article.getBody())
                    .setPositiveButton("Close", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return filteredList.size();
    }

    public void updateData(List<Article> newList) {
        articleList = newList;
        filteredList = new ArrayList<>(newList);
        notifyDataSetChanged();
    }

    public void filter(String text) {
        filteredList.clear();

        if (text.isEmpty()) {
            filteredList.addAll(articleList);
        } else {
            for (Article article : articleList) {
                if (article.getTitle().toLowerCase().contains(text.toLowerCase())) {
                    filteredList.add(article);
                }
            }
        }

        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, body;
        ImageView image;

        ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.txtTitle);
            body = itemView.findViewById(R.id.txtBody);
            image = itemView.findViewById(R.id.imgArticle);
        }
    }
}