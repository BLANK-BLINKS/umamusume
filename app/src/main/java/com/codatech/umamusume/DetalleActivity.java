package com.codatech.umamusume;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);

        setContentView(R.layout.detalle_activity);

        Button boton = findViewById(R.id.btnRegresar);

        TextView txtNombre = findViewById(R.id.txtNombre);
        TextView txtEstatura = findViewById(R.id.txtEstatura);
        TextView txtCumple = findViewById(R.id.txtCumple);
        TextView txtAptitudes = findViewById(R.id.txtAptitudes);
        TextView txtEstilo = findViewById(R.id.txtEstilo);
        TextView txtDescripcion = findViewById(R.id.txtDescripcion);
        ImageView imageView = findViewById(R.id.imageView);

        Intent intent = getIntent();

        if (intent != null){
            String nombre = intent.getStringExtra("NOMBRE");
            String estatura = intent.getStringExtra("ESTATURA");
            String cumple = intent.getStringExtra("CUMPLEAÑOS");
            String aptitudes = intent.getStringExtra("APTITUDES");
            String estilo = intent.getStringExtra("ESTILO");
            String descripcion = intent.getStringExtra("DESCRIPCION");

            int imagenId = intent.getIntExtra("IMAGEN", 0);

            txtNombre.setText(nombre);
            txtEstatura.setText(estatura);
            txtCumple.setText(cumple);
            txtAptitudes.setText(aptitudes);
            txtEstilo.setText(estilo);
            txtDescripcion.setText(descripcion);

            if (imagenId != 0){
                imageView.setImageResource(imagenId);
            }
        }

        boton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
