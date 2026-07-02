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

public class CategoriesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_categories, container, false);

        RecyclerView rvCategories = view.findViewById(R.id.rv_categories);
        
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("Women", R.drawable.midi_dress));
        categories.add(new Category("Men's", R.drawable.shirt));
        categories.add(new Category("Kids", android.R.drawable.ic_menu_gallery));
        categories.add(new Category("Bags", R.drawable.quilted_bag));
        categories.add(new Category("Shoes", R.drawable.sneakers));
        categories.add(new Category("Accessories", R.drawable.watches));

        rvCategories.setLayoutManager(new LinearLayoutManager(getContext()));
        rvCategories.setAdapter(new CategoryAdapter(categories));

        return view;
    }
}