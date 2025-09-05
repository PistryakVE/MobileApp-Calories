package com.example.calories;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SelectProducts extends AppCompatActivity {
    RecyclerView recyclerView;
    ProductAdapter adapter;
    private com.example.calories.DatabaseHelper dbHelper;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_product);
        String currentUsername = getIntent().getStringExtra("username");
        long blockId = getIntent().getLongExtra("blockId",-1);
        int blockIdInt = (int) blockId;
        recyclerView = findViewById(R.id.productRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);
        List<Product> products = dbHelper.getAllProducts();

        adapter = new ProductAdapter(this, products, dbHelper, currentUsername, blockIdInt);
        recyclerView.setAdapter(adapter);

        EditText dishNameInput = findViewById(R.id.dishNameInput);
        dishNameInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString()); // вызываем метод фильтрации адаптера
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }


}
