package com.itq.fasteat.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.itq.fasteat.R;

public class LoginActivity extends AppCompatActivity {
    private EditText etEmail, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnDemoEstudiante = findViewById(R.id.btnDemoEstudiante);
        Button btnDemoCafeteria = findViewById(R.id.btnDemoCafeteria);

        btnDemoEstudiante.setOnClickListener(v -> {
            etEmail.setText("estudiante@itq.edu.mx");
            etPassword.setText("123456");
        });

        btnDemoCafeteria.setOnClickListener(v -> {
            etEmail.setText("cocina@itq.edu.mx");
            etPassword.setText("123456");
        });

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Ingresa correo y contraseña", Toast.LENGTH_SHORT).show();
                return;
            }
            String rol = email.startsWith("cocina") ? "cafeteria" : "estudiante";
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("ROL", rol);
            intent.putExtra("USUARIO_ID", email);
            startActivity(intent);
        });
    }
}