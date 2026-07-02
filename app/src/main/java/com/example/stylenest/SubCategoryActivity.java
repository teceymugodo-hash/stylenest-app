package com.example.stylenest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SubCategoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sub_category);

        String category = getIntent().getStringExtra("category_name");
        TextView tvTitle = findViewById(R.id.tv_subcategory_title);
        if (category != null) {
            tvTitle.setText(category);
        }

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        RecyclerView rvSubCategories = findViewById(R.id.rv_subcategories);
        rvSubCategories.setLayoutManager(new LinearLayoutManager(this));

        List<Category> subCategories = new ArrayList<>();
        if ("Women".equals(category)) {
            subCategories.add(new Category("Women's Tops", R.drawable.blouse));
            subCategories.add(new Category("Dresses", R.drawable.midi_dress));
            subCategories.add(new Category("Trousers", R.drawable.straight_leg_trousers));
            subCategories.add(new Category("Skirts", R.drawable.midi_skirt));
            subCategories.add(new Category("Jeans", R.drawable.straight_leg_jeans));
            subCategories.add(new Category("Hoodies", R.drawable.pullover_hoodie));
        } else if ("Men's".equals(category)) {
            subCategories.add(new Category("T-shirts", R.drawable.tshirt));
            subCategories.add(new Category("Jeans", R.drawable.straight_leg_jeans));
            subCategories.add(new Category("Shirts", R.drawable.oxford_shirt));
            subCategories.add(new Category("Trousers", R.drawable.straight_leg_trousers));
            subCategories.add(new Category("Hoodies", R.drawable.pullover_hoodie));
            subCategories.add(new Category("Jackets", R.drawable.bomber_jacket));
        } else if ("Kids".equals(category)) {
            subCategories.add(new Category("Girls", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Boys", android.R.drawable.ic_menu_gallery));
        } else if ("Girls".equals(category)) {
            subCategories.add(new Category("Girls' Dresses", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Girls' Tops & T-Shirts", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Girls' Skirts", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Girls' Shorts", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Girls' Jeans", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Girls' Trousers", android.R.drawable.ic_menu_gallery));
        } else if ("Boys".equals(category)) {
            subCategories.add(new Category("Boys' T-Shirts", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Boys' Shirts", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Boys' Hoodies & Sweatshirts", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Boys' Jackets & Coats", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Boys' Jeans", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Boys' Trousers", android.R.drawable.ic_menu_gallery));
            subCategories.add(new Category("Boys' Shorts", android.R.drawable.ic_menu_gallery));
        }

        rvSubCategories.setAdapter(new CategoryAdapter(subCategories, category));
    }
}