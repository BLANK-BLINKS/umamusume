package com.codatech.umamusume;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.main_activity);

        ImageView imgOguri = findViewById(R.id.img1);
        ImageView imgKita = findViewById(R.id.img2);
        ImageView imgSpe = findViewById(R.id.img3);
        ImageView imgMaru = findViewById(R.id.img4);

        imgOguri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MainActivity.this, DetalleActivity.class);

                intent.putExtra("NOMBRE", "Oguri Cap");
                intent.putExtra("ESTATURA", "Estatura: 167cm");
                intent.putExtra("CUMPLEAÑOS", "Cumpleaños: Marzo 27");
                intent.putExtra("APTITUDES", "Turf: A | Dirt: B");
                intent.putExtra("ESTILO", "Estilo: Pace Chaser");
                intent.putExtra("DESCRIPCION", "Una chica caballo con un apetito voraz y un talento natural extraordinario.");

                intent.putExtra("IMAGEN", R.drawable.oguri_cap);

                startActivity(intent);

            }
        });

        imgKita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MainActivity.this, DetalleActivity.class);

                intent.putExtra("NOMBRE", "Kitasan Black");
                intent.putExtra("ESTATURA", "Estatura: 162cm");
                intent.putExtra("CUMPLEAÑOS", "Cumpleaños: Marzo 10");
                intent.putExtra("APTITUDES", "Turf: A | Dirt: G");
                intent.putExtra("ESTILO", "Estilo: Front Runner");
                intent.putExtra("DESCRIPCION", "Una alegre y entusiasta chica caballo que adora los festivales y siempre busca animar a todos a su alrededor.");

                intent.putExtra("IMAGEN", R.drawable.kitasan_black);

                startActivity(intent);

            }
        });

        imgSpe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MainActivity.this, DetalleActivity.class);

                intent.putExtra("NOMBRE", "Special Week");
                intent.putExtra("ESTATURA", "Estatura: 158cm");
                intent.putExtra("CUMPLEAÑOS", "Cumpleaños: Mayo 2");
                intent.putExtra("APTITUDES", "Turf: A | Dirt: G");
                intent.putExtra("ESTILO", "Estilo: Pace Chaser");
                intent.putExtra("DESCRIPCION", "Chica proveniente de Hokkaido que sueña con convertirse en la mejor chica caballo de Japón.");

                intent.putExtra("IMAGEN", R.drawable.special_week);

                startActivity(intent);

            }
        });

        imgMaru.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MainActivity.this, DetalleActivity.class);

                intent.putExtra("NOMBRE", "Maruzensky");
                intent.putExtra("ESTATURA", "Estatura: 164cm");
                intent.putExtra("CUMPLEAÑOS", "Cumpleaños: Mayo 19");
                intent.putExtra("APTITUDES", "Turf: A | Dirt: D");
                intent.putExtra("ESTILO", "Estilo: Front Runner");
                intent.putExtra("DESCRIPCION", "Es una demonio de la velocidad que adora la pura alegría del viento en su rostro. En carretera, su hot rod es el que está ardiendo goma, pero en una carrera, son sus propios pies los que arrasan la pista.");

                intent.putExtra("IMAGEN", R.drawable.maruzensky);

                startActivity(intent);

            }
        });
    }
}