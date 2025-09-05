package com.example.calories;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Auth extends AppCompatActivity {

    private EditText usernameEditText, passwordEditText;
    private Button loginButton, registerButton;
    private com.example.calories.DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.authenticate);

        // Инициализация объекта DatabaseHelper
        databaseHelper = new com.example.calories.DatabaseHelper(this);

        // Находим элементы интерфейса
        usernameEditText = findViewById(R.id.username_edit_text);
        passwordEditText = findViewById(R.id.password_edit_text);
        loginButton = findViewById(R.id.login_button);
        registerButton = findViewById(R.id.register_button);

        // Настраиваем обработчики нажатия кнопок
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameEditText.getText().toString();
                String password = passwordEditText.getText().toString();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(Auth.this, "Пожалуйста, заполните все поля", Toast.LENGTH_SHORT).show();
                    return; // Выход из метода, если какое-то поле не заполнено
                }

                // Проверяем правильность введенных данных с помощью DatabaseHelper
                boolean isValid = databaseHelper.checkUser(username, password);

                if (isValid) {
                    // Переходим на главный экран, если введенные данные правильные
                    Intent intent = new Intent(Auth.this, com.example.calories.Profile.class);
                    intent.putExtra("username", username); // Добавляем имя пользователя в Intent
                    startActivity(intent);
                    finish(); // Закрываем активность входа
                } else {
                    // Выводим сообщение об ошибке, если введенные данные неправильные
                    Toast.makeText(Auth.this, "Неверный логин или пароль", Toast.LENGTH_SHORT).show();
                }
            }
        });

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Auth.this, Register.class);
                startActivity(intent);
            }
        });

    }
}
