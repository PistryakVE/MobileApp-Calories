package com.example.calories;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private LinearLayout mealListContainer;
    private com.example.calories.DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        TextView proteinText = findViewById(R.id.proteinText);
        TextView fatText = findViewById(R.id.fatText);
        TextView carbText = findViewById(R.id.carbText);
        TextView kkalText = findViewById(R.id.kkalText);

        // Получаем имя пользователя из Intent
        String currentUsername = getIntent().getStringExtra("username");
        dbHelper = new DatabaseHelper(this);  // Передаем контекст
        updateNutritionStats();

        mealListContainer = findViewById(R.id.mealListContainer);
        Button addMealButton = findViewById(R.id.addMealButton);
        Button buttonProfile = findViewById(R.id.nav_profile);
        Button buttonWater = findViewById(R.id.nav_water);

        // Слушатель для добавления нового блока пищи
        addMealButton.setOnClickListener(v -> addMealBlock());

        // Загружаем блоки пищи из базы данных для текущего пользователя
        loadMealBlocksForUser(currentUsername);

        // Слушатель для перехода в профиль
        buttonProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Profile.class);
            intent.putExtra("username", currentUsername); // Добавляем имя пользователя в Intent
            startActivity(intent);
        });
        buttonWater.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Water.class);
            intent.putExtra("username", currentUsername); // Добавляем имя пользователя в Intent
            startActivity(intent);
        });
    }

    // Метод для загрузки блоков пищи для текущего пользователя
    private void loadMealBlocksForUser(String currentUsername) {
        int userId = dbHelper.getUserIdByUsername(currentUsername);
        List<MealBlock> blocks = dbHelper.getMealBlocksForUser(userId);

        // Показать уже загруженные блоки
        for (MealBlock block : blocks) {
            addMealBlock("Прием пищи " + block.getId(), block.getId()); // Используем ID или другой уникальный идентификатор, чтобы корректно отображать блок
        }
    }

    // Метод для добавления нового блока пищи
    private void addMealBlock() {
        addMealBlock("Прием пищи", -1); // -1 означает, что это новый блок
    }

    // Метод для добавления блока пищи с названием и идентификатором
    private void addMealBlock(String mealName, final long blockId) {
        String currentUsername = getIntent().getStringExtra("username");
        int userId = dbHelper.getUserIdByUsername(currentUsername);

        // Если blockId == -1, создаем новый блок пищи в базе данных
        long finalBlockId = (blockId == -1) ? dbHelper.insertMealBlock(mealName, userId) : blockId;

        // Создаем макет для блока приема пищи
        LinearLayout mealBlock = (LinearLayout) getLayoutInflater()
                .inflate(R.layout.meal_block, mealListContainer, false);
        mealBlock.setTag(finalBlockId); // Сохраняем ID блока в теге

        // Настройка кнопки добавления продуктов
        Button addButton = mealBlock.findViewById(R.id.add_button);
        addButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SelectProducts.class);
            intent.putExtra("username", currentUsername); // Передаем имя пользователя
            intent.putExtra("blockId", finalBlockId);       // Передаем ID блока
            startActivity(intent);
        });

        // Настроим заголовок блока
        TextView mealTitle = mealBlock.findViewById(R.id.mealTitle);
        mealTitle.setText(mealName);

        // Получаем список добавленных продуктов
        LinearLayout addedProductList = mealBlock.findViewById(R.id.addedProductList);
        TextView emptyMealText = mealBlock.findViewById(R.id.emptyMealText);

        List<String> addedProducts = dbHelper.getAddedProductsForBlock(finalBlockId);
        if (addedProducts.isEmpty()) {
            // Показываем текст "Здесь ничего нет"
            emptyMealText.setVisibility(View.VISIBLE);
        } else {
            // Скрываем текст и добавляем продукты
            emptyMealText.setVisibility(View.GONE);
            for (String productLine : addedProducts) {
                TextView productView = new TextView(this);
                productView.setText(productLine);
                addedProductList.addView(productView);
            }
        }

        // Настроим кнопку удаления блока
        ImageButton deleteButton = mealBlock.findViewById(R.id.deleteMealButton);
        deleteButton.setOnClickListener(v -> {
            Long blockIdToDelete = (Long) mealBlock.getTag();
            if (blockIdToDelete != null) {
                dbHelper.deleteBlockById(blockIdToDelete);  // Удаляем блок из базы данных
            }
            updateNutritionStats();
            // Удаляем блок визуально
            mealListContainer.removeView(mealBlock);
        });

        // Добавляем блок в контейнер
        mealListContainer.addView(mealBlock);
    }

    private void updateNutritionStats() {
        TextView proteinText = findViewById(R.id.proteinText);
        TextView fatText = findViewById(R.id.fatText);
        TextView carbText = findViewById(R.id.carbText);
        TextView kkalText = findViewById(R.id.kkalText);

        String currentUsername = getIntent().getStringExtra("username");
        int userId = dbHelper.getUserIdByUsername(currentUsername);
        NutritionStats stats = dbHelper.getTodayNutritionStats(userId);

        proteinText.setText(String.format(Locale.getDefault(), "%.1fg", stats.protein));
        fatText.setText(String.format(Locale.getDefault(), "%.1fg", stats.fat));
        carbText.setText(String.format(Locale.getDefault(), "%.1fg", stats.carbs));
        kkalText.setText(String.format(Locale.getDefault(), "%.0fк", stats.calories));
    }

}
