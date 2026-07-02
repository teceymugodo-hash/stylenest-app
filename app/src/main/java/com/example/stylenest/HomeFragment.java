package com.example.stylenest;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        RecyclerView rvFeatured = view.findViewById(R.id.rv_featured);
        RecyclerView rvNewArrivals = view.findViewById(R.id.rv_new_arrivals);

        List<Product> featuredProducts = new ArrayList<>();
        featuredProducts.add(new Product("Silk Dress", "Ksh 8,500", R.drawable.midi_dress, 
                java.util.Arrays.asList("Small", "Medium", "Large")));
        
        featuredProducts.add(new Product("Leather Jacket", "Ksh 15,000", android.R.drawable.ic_menu_gallery, 
                java.util.Arrays.asList("Small", "Medium", "Large", "X-Large")));
        
        featuredProducts.add(new Product("Wool Scarf", "Ksh 3,200", android.R.drawable.ic_menu_gallery, 
                java.util.Collections.singletonList("One Size")));

        List<Product> newArrivals = new ArrayList<>();
        newArrivals.add(new Product("Cotton T-Shirt", "Ksh 2,200", android.R.drawable.ic_menu_gallery, 
                java.util.Arrays.asList("Small", "Medium", "Large", "X-Large")));
        
        newArrivals.add(new Product("Denim Jeans", "Ksh 5,500", R.drawable.straight_leg_jeans, 
                java.util.Arrays.asList("Small", "Medium", "Large", "X-Large", "XX-Large")));
        
        newArrivals.add(new Product("Summer Hat", "Ksh 1,800", android.R.drawable.ic_menu_gallery, 
                java.util.Collections.singletonList("One Size")));

        rvFeatured.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvFeatured.setAdapter(new ProductAdapter(featuredProducts));

        rvNewArrivals.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvNewArrivals.setAdapter(new ProductAdapter(newArrivals));

        return view;
    }
}