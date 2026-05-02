package com.codatech.umamusume;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        EditText correo = findViewById(R.id.textMail);
        EditText contraseña = findViewById(R.id.textPassword);
        Button boton = findViewById(R.id.btnLogin);

        String mail = "emmanuel@example.dev";
        String password = "password";

        boton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mailIngresado = correo.getText().toString();
                String passwordIngresada = contraseña.getText().toString();

                if (mailIngresado.equals(mail) && passwordIngresada.equals(password)){
                    Toast.makeText(LoginActivity.this, "Bienvenido " + mailIngresado, Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                }
                else {
                    Toast.makeText(LoginActivity.this, "Error de credenciales", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}