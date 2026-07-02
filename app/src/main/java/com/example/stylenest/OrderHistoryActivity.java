package com.example.stylenest;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class OrderHistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
    }
}