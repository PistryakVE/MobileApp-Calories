package com.example.calories;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {
    private List<Product> productList;
    private List<Product> fullList;
    private Context context;
    private DatabaseHelper dbHelper;
    private String username;
    private Integer blockId;
    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView nameView, detailsView;
        Button selectButton;

        public ProductViewHolder(View itemView) {
            super(itemView);
            nameView = itemView.findViewById(R.id.productName);
            detailsView = itemView.findViewById(R.id.productDetails);
            selectButton = itemView.findViewById(R.id.selectProductButton);
        }
    }

    public ProductAdapter(Context context, List<Product> productList, DatabaseHelper dbHelper, String username, Integer blockId) {
        this.context = context;
        this.productList = new ArrayList<>(productList);
        this.fullList = new ArrayList<>(productList);
        this.dbHelper = dbHelper;
        this.username = username;
        this.blockId=blockId;
    }
    public void filter(String text) {
        productList.clear();
        if (text.isEmpty()) {
            productList.addAll(fullList);
        } else {
            text = text.toLowerCase();
            for (Product item : fullList) {
                if (item.getName().toLowerCase().contains(text)) {
                    productList.add(item);
                }
            }
        }
        notifyDataSetChanged();
    }
    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product p = productList.get(position);
        holder.nameView.setText(p.getName());
        holder.detailsView.setText(p.getDetails());
        holder.selectButton.setOnClickListener(v -> {
            showProductDialog(p);
        });

    }
    private void showProductDialog(Product product) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_select_product, null);
        builder.setView(dialogView);

        TextView productName = dialogView.findViewById(R.id.dialogProductName);
        EditText gramsInput = dialogView.findViewById(R.id.gramsInput);
        TextView nutritionInfo = dialogView.findViewById(R.id.nutritionInfo); // Новый элемент
        Button cancelButton = dialogView.findViewById(R.id.cancelButton);
        Button addButton = dialogView.findViewById(R.id.addButton);

        productName.setText(product.getName());

        AlertDialog dialog = builder.create();

        // Обработка кнопки "Отмена"
        cancelButton.setOnClickListener(v -> dialog.dismiss());

        // Обработка кнопки "Добавить"
        addButton.setOnClickListener(v -> {
            String gramsStr = gramsInput.getText().toString().trim();
            if (!gramsStr.isEmpty()) {
                int grams = Integer.parseInt(gramsStr);
                float factor = grams / 100f;
                String productname = product.getName();
                int calories = Math.round(product.getCalories() * factor);
                int protein = Math.round(product.getProtein() * factor);
                int fat = Math.round(product.getFat() * factor);
                int carbs = Math.round(product.getCarbs() * factor);

                boolean success = dbHelper.insertAddedProduct(username,productname, grams, calories, protein, fat, carbs,blockId);

                if (success) {
                    dialog.dismiss();
                    Intent intent = new Intent(context, MainActivity.class);
                    intent.putExtra("username", username);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); // чтобы не плодить активити
                    context.startActivity(intent);
                }
            } else {
                gramsInput.setError("Введите граммы");
            }
        });

        // Автоматический пересчет при вводе
        gramsInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                String gramsStr = s.toString().trim();
                if (!gramsStr.isEmpty()) {
                    try {
                        int grams = Integer.parseInt(gramsStr);
                        float factor = grams / 100f;

                        float calories = product.getCalories() * factor;
                        float protein = product.getProtein() * factor;
                        float fat = product.getFat() * factor;
                        float carbs = product.getCarbs() * factor;

                        String info = String.format(Locale.getDefault(),
                                "Ккал: %.1f • Б: %.1fg • Ж: %.1fg • У: %.1fg",
                                calories, protein, fat, carbs);

                        nutritionInfo.setText(info);
                    } catch (NumberFormatException e) {
                        nutritionInfo.setText("Ккал: 0 • Б: 0г • Ж: 0г • У: 0г");
                    }
                } else {
                    nutritionInfo.setText("Ккал: 0 • Б: 0г • Ж: 0г • У: 0г");
                }
            }
        });

        dialog.show();
    }


    @Override
    public int getItemCount() {
        return productList.size();
    }
}
