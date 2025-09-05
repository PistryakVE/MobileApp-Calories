package com.example.calories;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class Water extends AppCompatActivity {
    private LinearLayout waterListContainer;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.water);

        Button buttonProfile = findViewById(R.id.nav_profile);
        Button buttonMain = findViewById(R.id.nav_home);
        Button addWaterButton = findViewById(R.id.addWaterButton);

        dbHelper = new DatabaseHelper(this);
        waterListContainer = findViewById(R.id.waterContainer);

        String currentUsername = getIntent().getStringExtra("username");

        // Загрузка ранее сохранённых блоков воды
        loadWaterBlocksForUser(currentUsername);
        updateWater();

        // Добавление нового блока
        addWaterButton.setOnClickListener(v -> addWaterBlock());

        // Переход в профиль
        buttonProfile.setOnClickListener(v -> {
            Intent intent = new Intent(Water.this, Profile.class);
            intent.putExtra("username", currentUsername);
            startActivity(intent);
        });

        // Переход в основную активность
        buttonMain.setOnClickListener(v -> {
            Intent intent = new Intent(Water.this, MainActivity.class);
            intent.putExtra("username", currentUsername);
            startActivity(intent);
        });
    }

    private void loadWaterBlocksForUser(String currentUsername) {
        int userId = dbHelper.getUserIdByUsername(currentUsername);
        List<WaterBlock> blocks = dbHelper.getWaterBlocksForUser(userId);

        for (WaterBlock block : blocks) {
            addWaterBlock(block.getTime(), block.getMl(), block.getId());
        }
    }

    private void addWaterBlock() {
        EditText currentWaterInput = findViewById(R.id.currentWaterInput);
        String mlText = currentWaterInput.getText().toString().trim();

        if (mlText.isEmpty()) {
            currentWaterInput.setError("Введите количество воды");
            return;
        }

        int ml;
        try {
            ml = Integer.parseInt(mlText);
        } catch (NumberFormatException e) {
            currentWaterInput.setError("Некорректное значение");
            return;
        }

        if (ml <= 0) {
            currentWaterInput.setError("Введите значение больше нуля");
            return;
        }
        Calendar calendar = Calendar.getInstance();

        Date updatedDate = calendar.getTime();
        String time = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(updatedDate);
        addWaterBlock(time, ml, -1);
        currentWaterInput.setText("");
        updateWater();
    }

    private void addWaterBlock(String time, int ml, final long blockId) {
        long finalBlockId = blockId;

        if (blockId == -1) {
            String currentUsername = getIntent().getStringExtra("username");
            int userId = dbHelper.getUserIdByUsername(currentUsername);
            finalBlockId = dbHelper.insertWater(time, ml, userId);
        }

        LinearLayout waterBlock = (LinearLayout) getLayoutInflater()
                .inflate(R.layout.water_block, waterListContainer, false);
        waterBlock.setTag(finalBlockId);

        TextView timeTitle = waterBlock.findViewById(R.id.timeText);
        timeTitle.setText(time);

        TextView amountTitle = waterBlock.findViewById(R.id.amountText);
        amountTitle.setText(String.format(Locale.getDefault(), "%d мл", ml));

        ImageButton deleteButton = waterBlock.findViewById(R.id.deleteWaterButton);
        deleteButton.setOnClickListener(v -> {
            Long blockIdToDelete = (Long) waterBlock.getTag();
            if (blockIdToDelete != null) {
                dbHelper.deleteWaterById(blockIdToDelete);
            }
            waterListContainer.removeView(waterBlock);
            updateWater();
        });

        waterListContainer.addView(waterBlock);
    }

    private void updateWater() {
        TextView waterText = findViewById(R.id.totalWaterText);
        String currentUsername = getIntent().getStringExtra("username");
        int userId = dbHelper.getUserIdByUsername(currentUsername);
        int totalWater = dbHelper.getTodayWater(userId);
        waterText.setText(String.format(Locale.getDefault(), "Итого за день: %d мл", totalWater));
    }
}
