package com.example.stylenest;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

import android.content.Intent;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private final List<Category> categoryList;
    private String parentCategory;

    public CategoryAdapter(List<Category> categoryList) {
        this.categoryList = categoryList;
    }

    public CategoryAdapter(List<Category> categoryList, String parentCategory) {
        this.categoryList = categoryList;
        this.parentCategory = parentCategory;
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        Category category = categoryList.get(position);
        holder.tvName.setText(category.getName());
        holder.ivCategory.setImageResource(category.getImageResource());

        holder.itemView.setOnClickListener(v -> {
            Intent intent;
            if ("Women".equals(category.getName()) || "Men's".equals(category.getName()) || "Kids".equals(category.getName()) || "Girls".equals(category.getName()) || "Boys".equals(category.getName())) {
                intent = new Intent(v.getContext(), SubCategoryActivity.class);
            } else {
                intent = new Intent(v.getContext(), ProductListActivity.class);
            }
            intent.putExtra("category_name", category.getName());
            intent.putExtra("parent_category", parentCategory);
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return categoryList.size();
    }

    static class CategoryViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCategory;
        TextView tvName;

        public CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCategory = itemView.findViewById(R.id.iv_category);
            tvName = itemView.findViewById(R.id.tv_category_name);
        }
    }
}