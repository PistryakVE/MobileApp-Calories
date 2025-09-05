package com.example.calories;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class Profile  extends AppCompatActivity {
    private com.example.calories.DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile);

        final EditText nameInput = findViewById(R.id.name_input);
        final EditText weightInput = findViewById(R.id.weight_input);
        final EditText heightInput = findViewById(R.id.height_input);
        final EditText ageInput = findViewById(R.id.age_input);

        final TextView kkalTitle = findViewById(R.id.kkal_title);
        final TextView recommendTitle = findViewById(R.id.recommend_title);

        Button buttonCancel = findViewById(R.id.cancel_button);
        Button buttonSave = findViewById(R.id.save_button);
        Button buttonChange = findViewById(R.id.change_button);

        Button buttonMain = findViewById(R.id.nav_home);
        Button buttonWater= findViewById(R.id.nav_water);


        databaseHelper = new com.example.calories.DatabaseHelper(this);

        String currentUsername = getCurrentUsername();
        loadUserProfile(currentUsername);
        boolean isEmptyName = databaseHelper.isNameEmpty(currentUsername);
        System.out.println("Name is "+ isEmptyName);
        if (isEmptyName){
            buttonChange.setVisibility(View.INVISIBLE); // Скрываем кнопку "изменить данные"
            kkalTitle.setVisibility(View.INVISIBLE); // Скрываем надписи
            recommendTitle.setVisibility(View.INVISIBLE);
        }
        else{
            buttonCancel.setVisibility(View.INVISIBLE);
            buttonSave.setVisibility(View.INVISIBLE);
            String weightStr = weightInput.getText().toString().trim();
            String heightStr = heightInput.getText().toString().trim();
            String ageStr = ageInput.getText().toString().trim();

            int weight = Integer.parseInt(weightStr);
            int height = Integer.parseInt(heightStr);
            int age = Integer.parseInt(ageStr);

            Spinner goalSpinner = findViewById(R.id.goal_spinner);
            String selectedGoal = goalSpinner.getSelectedItem().toString();

            Spinner lifeStyleSpinner = findViewById(R.id.lifestyle_spinner);
            String selectedLifeStyle = lifeStyleSpinner.getSelectedItem().toString();

            Spinner genderSpinner = findViewById(R.id.gender_spinner);
            String selectedGender = genderSpinner.getSelectedItem().toString();

            int goalId = databaseHelper.getGoalId(selectedGoal);
            int lifestyleId = databaseHelper.getLifestyleId(selectedLifeStyle);
            int sexId = databaseHelper.getSexId(selectedGender);

            nameInput.setEnabled(false);
            weightInput.setEnabled(false);
            heightInput.setEnabled(false);
            ageInput.setEnabled(false);

            double bmr=0;
            switch (sexId) {
                case 1: bmr = 88.36 + (13.4 * weight) + (4.8 * height) - (5.7 * age);break;
                case 2: bmr = 447.6 + (9.2 * weight) + (3.1 * height) - (4.3 * age);break;

            }

            double activityFactor = 1.2;
            switch (lifestyleId) {
                case 1: activityFactor = 1.2; break;
                case 2: activityFactor = 1.375; break;
                case 3: activityFactor = 1.55; break;
            }

            double goalFactor = 1.0;
            switch (goalId) {
                case 1: goalFactor = 0.85; break;
                case 2: goalFactor = 1.0; break;
                case 3: goalFactor = 1.15; break;
            }

            double dailyCalories = bmr * activityFactor * goalFactor;
            int roundedCalories = (int) Math.round(dailyCalories);

            kkalTitle.setText("Ваша дневная норма: " + roundedCalories + " ккал");
        }



        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                String name = nameInput.getText().toString().trim();
                String weightStr = weightInput.getText().toString().trim();
                String heightStr = heightInput.getText().toString().trim();
                String ageStr = ageInput.getText().toString().trim();

                if (name.isEmpty() || weightStr.isEmpty() || heightStr.isEmpty() || ageStr.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Пожалуйста, заполните все поля", Toast.LENGTH_SHORT).show();
                    return;
                }
                int weight, height, age;
                try {
                    weight = Integer.parseInt(weightStr);
                    height = Integer.parseInt(heightStr);
                    age = Integer.parseInt(ageStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Вес, рост и возраст должны быть числами", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (weight <= 0 || height <= 0 || age <= 0) {
                    Toast.makeText(getApplicationContext(), "Вес, рост и возраст должны быть больше 0", Toast.LENGTH_SHORT).show();
                    return;
                }
                Spinner goalSpinner = findViewById(R.id.goal_spinner);
                String selectedGoal = goalSpinner.getSelectedItem().toString();

                Spinner lifeStyleSpinner = findViewById(R.id.lifestyle_spinner);
                String selectedLifeStyle = lifeStyleSpinner.getSelectedItem().toString();

                Spinner genderSpinner = findViewById(R.id.gender_spinner);
                String selectedGender = genderSpinner.getSelectedItem().toString();

                int goalId = databaseHelper.getGoalId(selectedGoal);
                int lifestyleId = databaseHelper.getLifestyleId(selectedLifeStyle);
                int sexId = databaseHelper.getSexId(selectedGender);

                String userName = getCurrentUsername();
                databaseHelper.updateUser(userName, name, weight, height, age, goalId, lifestyleId, sexId);

                nameInput.setEnabled(false);
                weightInput.setEnabled(false);
                heightInput.setEnabled(false);
                ageInput.setEnabled(false);

                double bmr=0;
                switch (sexId) {
                    case 1: bmr = 88.36 + (13.4 * weight) + (4.8 * height) - (5.7 * age);break;
                    case 2: bmr = 447.6 + (9.2 * weight) + (3.1 * height) - (4.3 * age);break;

                }

                double activityFactor = 1.2;
                switch (lifestyleId) {
                    case 1: activityFactor = 1.2; break;
                    case 2: activityFactor = 1.375; break;
                    case 3: activityFactor = 1.55; break;
                }

                double goalFactor = 1.0;
                switch (goalId) {
                    case 1: goalFactor = 0.85; break;
                    case 2: goalFactor = 1.0; break;
                    case 3: goalFactor = 1.15; break;
                }

                double dailyCalories = bmr * activityFactor * goalFactor;
                int roundedCalories = (int) Math.round(dailyCalories);
                buttonSave.setVisibility(View.INVISIBLE);
                buttonCancel.setVisibility(View.INVISIBLE);
                buttonChange.setVisibility(View.VISIBLE);
                kkalTitle.setVisibility(View.VISIBLE);
                recommendTitle.setVisibility(View.VISIBLE);
                kkalTitle.setText("Ваша дневная норма: " + roundedCalories + " ккал");
            }
        });


        buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isEmptyName = databaseHelper.isNameEmpty(currentUsername);
                if (isEmptyName){
                    return;
                }else{
                buttonSave.setVisibility(View.INVISIBLE); // Скрываем кнопку "сохранить"
                buttonCancel.setVisibility(View.INVISIBLE); // Скрываем кнопку "отмена"
                buttonChange.setVisibility(View.VISIBLE); // Открываем кнопку "Изменить"

                nameInput.setEnabled(false);
                weightInput.setEnabled(false);
                heightInput.setEnabled(false);
                ageInput.setEnabled(false);
                }
            }
        });

        buttonMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this, MainActivity.class);
                intent.putExtra("username", getCurrentUsername()); // Добавляем имя пользователя в Intent
                startActivity(intent);
            }
        });

        buttonWater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this, Water.class);
                intent.putExtra("username", getCurrentUsername()); // Добавляем имя пользователя в Intent
                startActivity(intent);
            }
        });
        buttonChange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nameInput.setEnabled(true);
                weightInput.setEnabled(true);
                heightInput.setEnabled(true);
                ageInput.setEnabled(true);
                buttonSave.setVisibility(View.VISIBLE); // Скрываем кнопку "сохранить"
                buttonCancel.setVisibility(View.VISIBLE); // Скрываем кнопку "отмена"
                buttonChange.setVisibility(View.INVISIBLE); // Открываем кнопку "Изменить"
                kkalTitle.setVisibility(View.VISIBLE); // Открываем текст
                recommendTitle.setVisibility(View.VISIBLE);
            }
        });
    }

    public String getCurrentUsername() {
        // Получаем имя пользователя из Intent, переданного из LoginActivity
        Intent intent = getIntent();
        String username = intent.getStringExtra("username");
        System.out.println("Received username: " + username);
        return username != null ? username : ""; // Возвращаем имя пользователя или пустую строку, если имя не найдено

    }
    // Допустим, это ваш метод, который вызывается при переходе на профиль пользователя

    public void loadUserProfile(String userName) {
        // Получаем данные пользователя из базы данных
        List<String> userData = databaseHelper.getUserData(userName);
        final EditText nameInput = findViewById(R.id.name_input);
        final EditText weightInput = findViewById(R.id.weight_input);
        final EditText heightInput = findViewById(R.id.height_input);
        final EditText ageInput = findViewById(R.id.age_input);
        if (userData != null && userData.size() == 7) {
            // Заполняем поля данными
            nameInput.setText(userData.get(0)); // name
            weightInput.setText(userData.get(1)); // weight
            heightInput.setText(userData.get(2)); // height
            ageInput.setText(userData.get(3)); // age

            // Получаем id для goal, lifestyle, sex из списка
            int goalId = Integer.parseInt(userData.get(4));
            int lifestyleId = Integer.parseInt(userData.get(5));
            int sexId = Integer.parseInt(userData.get(6));

            // Подгружаем данные для Spinner (goal, lifestyle, sex)
            Spinner goalSpinner = findViewById(R.id.goal_spinner);
            Spinner lifestyleSpinner = findViewById(R.id.lifestyle_spinner);
            Spinner genderSpinner = findViewById(R.id.gender_spinner);

            // Устанавливаем значения в спиннеры на основе id
            goalSpinner.setSelection(goalId -1);
            lifestyleSpinner.setSelection(lifestyleId -1);
            genderSpinner.setSelection(sexId - 1);
        }
    }


}
