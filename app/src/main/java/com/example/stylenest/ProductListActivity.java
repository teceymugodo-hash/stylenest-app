package com.example.stylenest;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ProductListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        String category = getIntent().getStringExtra("category_name");
        String parentCategory = getIntent().getStringExtra("parent_category");
        
        TextView tvTitle = findViewById(R.id.tv_category_title);
        if (category != null) {
            tvTitle.setText(category);
        }

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        RecyclerView rvProducts = findViewById(R.id.rv_products);
        rvProducts.setLayoutManager(new GridLayoutManager(this, 2));

        // Mock data for the category
        List<Product> products = new ArrayList<>();
        List<String> commonSizes = java.util.Arrays.asList("Small", "Medium", "Large", "X-Large", "XX-Large");

        if ("Tops".equals(category) || "Women's Tops".equals(category)) {
            products.add(new Product("T-Shirts", "Ksh 1,200", R.drawable.tshirt, commonSizes));
            products.add(new Product("Crop Tops", "Ksh 1,500", R.drawable.croptop, commonSizes));
            products.add(new Product("Tank Tops", "Ksh 1,200", R.drawable.tank_top, commonSizes));
            products.add(new Product("Camisoles", "Ksh 1,000", R.drawable.camisole, commonSizes));
            products.add(new Product("Blouses", "Ksh 2,500", R.drawable.blouse, commonSizes));
            products.add(new Product("Shirts", "Ksh 2,800", R.drawable.shirt, commonSizes));
            products.add(new Product("Peplum Tops", "Ksh 2,800", R.drawable.peplum_top, commonSizes));
            products.add(new Product("Bodysuits", "Ksh 2,200", R.drawable.bodysuit, commonSizes));
            products.add(new Product("Off-Shoulder Tops", "Ksh 3,000", R.drawable.off_shouldertop, commonSizes));
            products.add(new Product("Halter Tops", "Ksh 1,800", R.drawable.halter_top, commonSizes));
            products.add(new Product("Tube Tops", "Ksh 1,500", R.drawable.tube_top, commonSizes));
            products.add(new Product("Wrap Tops", "Ksh 2,400", R.drawable.wraptop, commonSizes));
            products.add(new Product("Tunic Tops", "Ksh 2,200", R.drawable.tunic_top, commonSizes));
        }
else if ("T-shirts".equals(category)) {
            products.add(new Product("Plain T-Shirts", "Ksh 1,200", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Graphic T-Shirts", "Ksh 1,800", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Oversized T-Shirts", "Ksh 2,200", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Polo T-Shirts", "Ksh 2,500", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Henley T-Shirts", "Ksh 2,400", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Long-Sleeve T-Shirts", "Ksh 2,000", android.R.drawable.ic_menu_gallery));
            products.add(new Product("V-Neck T-Shirts", "Ksh 1,200", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Crew Neck T-Shirts", "Ksh 1,200", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Sports T-Shirts", "Ksh 2,800", android.R.drawable.ic_menu_gallery));
        } else if ("Shirts".equals(category)) {
            products.add(new Product("Formal Shirts", "Ksh 3,500", R.drawable.formal_shirt));
            products.add(new Product("Casual Shirts", "Ksh 2,800", R.drawable.casual_shirt));
            products.add(new Product("Oxford Shirts", "Ksh 4,000", R.drawable.oxford_shirt));
            products.add(new Product("Denim Shirts", "Ksh 4,500", R.drawable.denim_jacket)); // Use denim_jacket as a placeholder if denim_shirt is missing
            products.add(new Product("Flannel Shirts", "Ksh 3,200", R.drawable.flannel_shirt));
            products.add(new Product("Linen Shirts", "Ksh 4,800", R.drawable.linen_shirt));
            products.add(new Product("Short-Sleeve Shirts", "Ksh 2,500", R.drawable.short_sleeve_shirt));
            products.add(new Product("Long-Sleeve Shirts", "Ksh 3,200", R.drawable.long_sleeve_shirt));
        } else if ("Jeans".equals(category)) {
            if ("Women".equals(parentCategory)) {
                products.add(new Product("Skinny Jeans", "Ksh 3,500", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Straight-Leg Jeans", "Ksh 3,800", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Wide-Leg Jeans", "Ksh 4,000", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Mom Jeans", "Ksh 3,600", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Boyfriend Jeans", "Ksh 4,200", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Flared Jeans", "Ksh 4,500", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Bootcut Jeans", "Ksh 4,000", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("High-Waisted Jeans", "Ksh 4,200", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Low-Rise Jeans", "Ksh 3,500", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Ripped Jeans", "Ksh 4,200", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Cropped Jeans", "Ksh 3,400", android.R.drawable.ic_menu_gallery, commonSizes));
            } else {
                products.add(new Product("Skinny Jeans", "Ksh 3,500", R.drawable.skinny_jeans, commonSizes));
                products.add(new Product("Slim-Fit Jeans", "Ksh 3,800", R.drawable.slim_fit_jeans, commonSizes));
                products.add(new Product("Straight-Leg Jeans", "Ksh 4,000", R.drawable.straight_leg_jeans, commonSizes));
                products.add(new Product("Relaxed-Fit Jeans", "Ksh 4,200", R.drawable.relaxed_fit_jeans, commonSizes));
                products.add(new Product("Bootcut Jeans", "Ksh 4,500", R.drawable.bootcut_jeans, commonSizes));
                products.add(new Product("Tapered Jeans", "Ksh 4,000", R.drawable.tapered_jeans, commonSizes));
                products.add(new Product("Ripped Jeans", "Ksh 4,800", R.drawable.ripped_jeans, commonSizes));
                products.add(new Product("Cargo Jeans", "Ksh 5,200", R.drawable.cargo_jeans, commonSizes));
                products.add(new Product("Stretch Jeans", "Ksh 3,800", R.drawable.stretch_jeans, commonSizes));
            }
        } else if ("Trousers".equals(category)) {
            if ("Women".equals(parentCategory)) {
                products.add(new Product("Wide-Leg Trousers", "Ksh 4,500", R.drawable.wide_leg_trousers, commonSizes));
                products.add(new Product("Straight-Leg Trousers", "Ksh 3,800", R.drawable.straight_leg_trousers, commonSizes));
                products.add(new Product("Slim-Fit Trousers", "Ksh 3,500", R.drawable.slim_fit_trousers, commonSizes));
                products.add(new Product("Tailored Trousers", "Ksh 5,200", R.drawable.tailored_trousers, commonSizes));
                products.add(new Product("Cargo Trousers", "Ksh 4,200", R.drawable.cargo_trousers, commonSizes));
                products.add(new Product("Palazzo Pants", "Ksh 4,000", R.drawable.palazzo_pants, commonSizes));
                products.add(new Product("Culottes", "Ksh 3,600", R.drawable.culottes, commonSizes));
                products.add(new Product("Linen Trousers", "Ksh 4,800", R.drawable.linen_trousers, commonSizes));
                products.add(new Product("Chinos", "Ksh 3,200", R.drawable.chinos, commonSizes));
                products.add(new Product("Joggers", "Ksh 2,800", R.drawable.joggers, commonSizes));
                products.add(new Product("Leather Trousers", "Ksh 8,500", R.drawable.leather_trousers, commonSizes));
                products.add(new Product("High-Waisted Trousers", "Ksh 4,500", R.drawable.high_waisted_trousers, commonSizes));
            } else {
                products.add(new Product("Chinos", "Ksh 3,200", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Formal Trousers", "Ksh 4,000", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Cargo Trousers", "Ksh 3,800", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Joggers", "Ksh 2,500", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Linen Trousers", "Ksh 4,500", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Slim-Fit Trousers", "Ksh 3,500", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Straight-Leg Trousers", "Ksh 3,500", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Track Pants", "Ksh 2,200", android.R.drawable.ic_menu_gallery, commonSizes));
            }
        } else if ("Skirts".equals(category)) {
            products.add(new Product("Mini Skirts", "Ksh 2,500", android.R.drawable.ic_menu_gallery, commonSizes));
            products.add(new Product("Midi Skirts", "Ksh 3,200", R.drawable.midi_skirt, commonSizes));
            products.add(new Product("Maxi Skirts", "Ksh 3,800", R.drawable.maxi_skirt, commonSizes));
            products.add(new Product("Pencil Skirts", "Ksh 2,800", R.drawable.pencil_skirt, commonSizes));
            products.add(new Product("Pleated Skirts", "Ksh 3,500", R.drawable.pleated_skirt, commonSizes));
            products.add(new Product("A-Line Skirts", "Ksh 3,000", R.drawable.a_line_skirt, commonSizes));
            products.add(new Product("Denim Skirts", "Ksh 3,200", R.drawable.denim_skirt, commonSizes));
            products.add(new Product("Wrap Skirts", "Ksh 3,400", R.drawable.wrap_skirt, commonSizes));
            products.add(new Product("Tiered Skirts", "Ksh 3,800", R.drawable.tiered_skirt, commonSizes));
            products.add(new Product("Bodycon Skirts", "Ksh 2,600", R.drawable.bodycon_skirt, commonSizes));
            products.add(new Product("Cargo Skirts", "Ksh 3,500", R.drawable.cargo_skirt, commonSizes));
            products.add(new Product("Tennis Skirts", "Ksh 2,800", android.R.drawable.ic_menu_gallery, commonSizes));
        } else if ("Hoodies".equals(category)) {
            if ("Women".equals(parentCategory)) {
                products.add(new Product("Pullover Hoodies", "Ksh 3,200", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Zip-Up Hoodies", "Ksh 3,500", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Oversized Hoodies", "Ksh 4,000", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Cropped Hoodies", "Ksh 2,800", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Graphic Hoodies", "Ksh 3,800", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Fleece Hoodies", "Ksh 4,200", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Sweatshirts (No Hood)", "Ksh 3,000", android.R.drawable.ic_menu_gallery, commonSizes));
                products.add(new Product("Matching Hoodie Sets", "Ksh 6,500", android.R.drawable.ic_menu_gallery, commonSizes));
            } else {
                products.add(new Product("Pullover Hoodies", "Ksh 3,500", R.drawable.pullover_hoodie));
                products.add(new Product("Zip-Up Hoodies", "Ksh 3,800", R.drawable.zip_up_hoodie));
                products.add(new Product("Oversized Hoodies", "Ksh 4,200", R.drawable.oversized_hoodie));
                products.add(new Product("Graphic Hoodies", "Ksh 4,500", R.drawable.graphic_hoodie));
                products.add(new Product("Fleece Hoodies", "Ksh 3,500", R.drawable.fleece_hoodie));
                products.add(new Product("Sports Hoodies", "Ksh 4,800", R.drawable.sports_hoodie));
                products.add(new Product("Sweatshirts", "Ksh 2,800", R.drawable.sweatshirt));
            }
        } else if ("Jackets".equals(category)) {
            products.add(new Product("Denim Jackets", "Ksh 5,500", R.drawable.denim_jacket));
            products.add(new Product("Leather Jackets", "Ksh 15,000", R.drawable.leather_jacket));
            products.add(new Product("Bomber Jackets", "Ksh 7,500", R.drawable.bomber_jacket));
            products.add(new Product("Puffer Jackets", "Ksh 8,500", R.drawable.puffer_jacket));
            products.add(new Product("Windbreakers", "Ksh 4,500", R.drawable.windbreaker));
            products.add(new Product("Blazers", "Ksh 10,000", R.drawable.blazer));
            products.add(new Product("Varsity Jackets", "Ksh 6,800", R.drawable.varsity_jacket));
            products.add(new Product("Parkas", "Ksh 12,500", R.drawable.parka));
            products.add(new Product("Trench Coats", "Ksh 14,000", R.drawable.trench_coat));
            products.add(new Product("Rain Jackets", "Ksh 5,800", R.drawable.rain_jacket));
        } else if ("Dresses".equals(category)) {
            products.add(new Product("Mini Dresses", "Ksh 4,500", R.drawable.mini_dress, commonSizes));
            products.add(new Product("Midi Dresses", "Ksh 5,500", R.drawable.midi_dress, commonSizes));
            products.add(new Product("Maxi Dresses", "Ksh 6,500", R.drawable.maxi_dress, commonSizes));
            products.add(new Product("Bodycon Dresses", "Ksh 4,800", R.drawable.bodycon_dress, commonSizes));
            products.add(new Product("A-Line Dresses", "Ksh 5,200", R.drawable.aligned_dress, commonSizes));
            products.add(new Product("Wrap Dresses", "Ksh 5,500", R.drawable.wrap_dress, commonSizes));
            products.add(new Product("Shirt Dresses", "Ksh 4,200", R.drawable.shirt_dress, commonSizes));
            products.add(new Product("Cocktail Dresses", "Ksh 7,500", R.drawable.cocktail_dress, commonSizes));
            products.add(new Product("Casual Dresses", "Ksh 3,800", R.drawable.casual_dress, commonSizes));
            products.add(new Product("Party Dresses", "Ksh 6,800", R.drawable.party_dress, commonSizes));
        } else if (category != null && category.contains("Dresses")) {
            products.add(new Product("Elegant " + category, "Ksh 6,500", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Summer " + category, "Ksh 4,500", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Classic " + category, "Ksh 5,500", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Modern " + category, "Ksh 7,200", android.R.drawable.ic_menu_gallery));
        } else if ("Bags".equals(category)) {
            products.add(new Product("Quilted Bags", "Ksh 4,500", R.drawable.quilted_bag));
            products.add(new Product("Box Bags", "Ksh 3,800", R.drawable.box_bag));
            products.add(new Product("Camera Bags", "Ksh 5,200", R.drawable.camera_bag));
            products.add(new Product("Sling Bags", "Ksh 2,500", R.drawable.sling_bag));
            products.add(new Product("Messenger Bags", "Ksh 4,200", R.drawable.messenger_bag));
            products.add(new Product("Backpacks", "Ksh 5,500", R.drawable.backpack));
            products.add(new Product("Mini Backpacks", "Ksh 3,200", R.drawable.mini_backpack));
            products.add(new Product("Laptop Bags", "Ksh 6,800", R.drawable.backpack)); // Using backpack as placeholder
            products.add(new Product("Briefcases", "Ksh 8,500", R.drawable.briefcase));
            products.add(new Product("Duffel Bags", "Ksh 7,200", R.drawable.duffel_bag));
            products.add(new Product("Travel Bags", "Ksh 12,000", R.drawable.travel_bag));
            products.add(new Product("Beach Bags", "Ksh 2,200", android.R.drawable.ic_menu_gallery));
        } else if ("Shoes".equals(category)) {
            products.add(new Product("Sneakers", "Ksh 4,500", R.drawable.sneakers));
            products.add(new Product("Running Shoes", "Ksh 5,500", R.drawable.running_shoes));
            products.add(new Product("Casual Shoes", "Ksh 3,500", R.drawable.casual_shoes));
            products.add(new Product("Formal Shoes", "Ksh 6,500", R.drawable.formal_shoes));
            products.add(new Product("Loafers", "Ksh 4,800", R.drawable.loafers));
            products.add(new Product("Boots", "Ksh 7,500", R.drawable.boots));
            products.add(new Product("Heels", "Ksh 4,200", R.drawable.heels));
            products.add(new Product("Flats", "Ksh 2,800", R.drawable.flats));
            products.add(new Product("Sandals", "Ksh 2,500", R.drawable.sandals));
            products.add(new Product("Slippers", "Ksh 1,200", R.drawable.slippers));
            products.add(new Product("School Shoes", "Ksh 3,200", R.drawable.school_shoes));
            products.add(new Product("Sports Shoes", "Ksh 5,800", R.drawable.sports_shoes));
        } else if ("Accessories".equals(category)) {
            products.add(new Product("Watches", "Ksh 5,000", R.drawable.watches));
            products.add(new Product("Jewelry", "Ksh 2,500", R.drawable.necklaces)); // Placeholder
            products.add(new Product("Necklaces", "Ksh 1,200", R.drawable.necklaces));
            products.add(new Product("Earrings", "Ksh 800", R.drawable.earrings));
            products.add(new Product("Bracelets", "Ksh 1,000", R.drawable.bracelets));
            products.add(new Product("Rings", "Ksh 1,500", R.drawable.rings));
            products.add(new Product("Belts", "Ksh 1,200", R.drawable.belts));
            products.add(new Product("Wallets", "Ksh 2,000", R.drawable.wallets));
            products.add(new Product("Caps", "Ksh 1,000", R.drawable.caps));
            products.add(new Product("Hats", "Ksh 1,500", R.drawable.hats));
        } else if ("Girls' Dresses".equals(category)) {
            products.add(new Product("Floral Summer Dress", "Ksh 1,500", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Party Tutu Dress", "Ksh 2,500", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Cotton Sundress", "Ksh 1,200", android.R.drawable.ic_menu_gallery));
        } else if ("Girls' Tops & T-Shirts".equals(category)) {
            products.add(new Product("Graphic Tee", "Ksh 800", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Glitter Top", "Ksh 1,200", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Polka Dot T-Shirt", "Ksh 950", android.R.drawable.ic_menu_gallery));
        } else if ("Girls' Skirts".equals(category)) {
            products.add(new Product("Pleated Mini Skirt", "Ksh 1,100", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Denim Skirt", "Ksh 1,400", android.R.drawable.ic_menu_gallery));
        } else if ("Girls' Shorts".equals(category)) {
            products.add(new Product("Denim Cut-offs", "Ksh 1,200", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Cycling Shorts", "Ksh 700", android.R.drawable.ic_menu_gallery));
        } else if ("Girls' Jeans".equals(category)) {
            products.add(new Product("Skinny Jeans", "Ksh 1,800", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Mom Jeans", "Ksh 2,000", android.R.drawable.ic_menu_gallery));
        } else if ("Girls' Trousers".equals(category)) {
            products.add(new Product("Cotton Leggings", "Ksh 600", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Cargo Trousers", "Ksh 1,600", android.R.drawable.ic_menu_gallery));
        } else if ("Boys' T-Shirts".equals(category)) {
            products.add(new Product("Superhero Tee", "Ksh 800", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Striped T-Shirt", "Ksh 750", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Plain Cotton Tee", "Ksh 600", android.R.drawable.ic_menu_gallery));
        } else if ("Boys' Shirts".equals(category)) {
            products.add(new Product("Checkered Shirt", "Ksh 1,200", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Denim Shirt", "Ksh 1,500", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Formal White Shirt", "Ksh 1,800", android.R.drawable.ic_menu_gallery));
        } else if ("Boys' Hoodies & Sweatshirts".equals(category)) {
            products.add(new Product("Fleece Hoodie", "Ksh 1,800", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Graphic Sweatshirt", "Ksh 1,500", android.R.drawable.ic_menu_gallery));
        } else if ("Boys' Jackets & Coats".equals(category)) {
            products.add(new Product("Windbreaker", "Ksh 2,500", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Padded Coat", "Ksh 3,500", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Denim Jacket", "Ksh 2,200", android.R.drawable.ic_menu_gallery));
        } else if ("Boys' Jeans".equals(category)) {
            products.add(new Product("Straight Leg Jeans", "Ksh 1,800", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Slim Fit Jeans", "Ksh 1,800", android.R.drawable.ic_menu_gallery));
        } else if ("Boys' Trousers".equals(category)) {
            products.add(new Product("Chino Trousers", "Ksh 1,500", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Cargo Pants", "Ksh 1,700", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Joggers", "Ksh 1,200", android.R.drawable.ic_menu_gallery));
        } else if ("Boys' Shorts".equals(category)) {
            products.add(new Product("Cargo Shorts", "Ksh 1,200", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Swim Shorts", "Ksh 900", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Cotton Shorts", "Ksh 1,000", android.R.drawable.ic_menu_gallery));
        } else {
            products.add(new Product("Item 1", "Ksh 3,500", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Item 2", "Ksh 5,200", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Item 3", "Ksh 4,200", android.R.drawable.ic_menu_gallery));
            products.add(new Product("Item 4", "Ksh 6,500", android.R.drawable.ic_menu_gallery));
        }

        rvProducts.setAdapter(new ProductAdapter(products));
    }
}