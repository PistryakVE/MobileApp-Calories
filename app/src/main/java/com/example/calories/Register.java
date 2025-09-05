package com.example.calories;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Register extends AppCompatActivity {

    private EditText usernameEditText, passwordEditText, repeatPasswordEditText;
    private Button loginButton, registerButton;
    private com.example.calories.DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.registration);

        // Инициализация объекта DatabaseHelper
        databaseHelper = new com.example.calories.DatabaseHelper(this);

        // Находим элементы интерфейса
        usernameEditText = findViewById(R.id.username_edit_text);
        passwordEditText = findViewById(R.id.password_edit_text);
        repeatPasswordEditText = findViewById(R.id.repeat_password_edit_text);
        loginButton = findViewById(R.id.login_button);
        registerButton = findViewById(R.id.register_button);

        // Настраиваем обработчики нажатия кнопок
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Register.this, Auth.class);
                startActivity(intent);
            }
        });

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameEditText.getText().toString();
                String password = passwordEditText.getText().toString();
                String repeatPassword = repeatPasswordEditText.getText().toString();

                if (username.isEmpty() || password.isEmpty()|| repeatPassword.isEmpty()) {
                    Toast.makeText(Register.this, "Пожалуйста, заполните все поля", Toast.LENGTH_SHORT).show();
                    return; // Выход из метода, если какое-то поле не заполнено
                }

                if (!password.equals(repeatPassword)) {
                    Toast.makeText(Register.this, "Пароли не совпадают", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Регистрируем пользователя с помощью DatabaseHelper
                boolean isRegistered = databaseHelper.addUser(username, password);

                if (isRegistered) {
                    // Выводим сообщение об успешной регистрации, если успешно
                    Toast.makeText(Register.this, "Пользователь зарегистрирован", Toast.LENGTH_SHORT).show();

                    // Переходим на главный экран, после успешной регистрации
                    Intent intent = new Intent(Register.this, com.example.calories.Profile.class);
                    intent.putExtra("username", username); // Добавляем имя пользователя в Intent

                    startActivity(intent);
                    finish(); // Закрываем активность входа
                } else {
                    // Выводим сообщение об ошибке, если пользователь уже существует
                    Toast.makeText(Register.this, "Пользователь уже существует", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}
