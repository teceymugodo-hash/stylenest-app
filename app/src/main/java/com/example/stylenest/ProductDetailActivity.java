package com.example.stylenest;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;

public class ProductDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);
        
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
        
        String name = getIntent().getStringExtra("product_name");
        String basePrice = getIntent().getStringExtra("product_price");
        int baseImage = getIntent().getIntExtra("product_image", android.R.drawable.ic_menu_gallery);
        ArrayList<String> sizes = getIntent().getStringArrayListExtra("product_sizes");
        
        ImageView ivImage = findViewById(R.id.iv_detail_image);
        TextView tvName = findViewById(R.id.tv_detail_name);
        TextView tvPrice = findViewById(R.id.tv_detail_price);
        ChipGroup cgSizes = findViewById(R.id.cg_sizes);
        
        if (name != null) {
            tvName.setText(name);
        }
        tvPrice.setText(basePrice);
        ivImage.setImageResource(baseImage);

        if (sizes != null) {
            for (String size : sizes) {
                Chip chip = new Chip(this);
                chip.setText(size);
                chip.setCheckable(true);
                cgSizes.addView(chip);
            }
        }
    }
}