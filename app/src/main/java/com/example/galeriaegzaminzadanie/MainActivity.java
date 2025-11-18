package com.example.galeriaegzaminzadanie;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private int[] zdjecia = {
            R.drawable.kot1,
            R.drawable.kot2,
            R.drawable.kot3,
            R.drawable.kot4
    };
    private Button lewo;
    private Button prawo;
    private int indeksaktualny = 0;
    private ImageView zdjecie;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        lewo = findViewById(R.id.button);
        prawo = findViewById(R.id.button2);
        zdjecie = findViewById(R.id.imageView);
        Switch switch2 = findViewById(R.id.switch1);
        EditText textfortnite = findViewById(R.id.editTextNumber);
        LinearLayout mejn = findViewById(R.id.main);
        textfortnite.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!textfortnite.getText().toString().isEmpty()){
                    indeksaktualny = Integer.parseInt(textfortnite.getText().toString());
                    if (indeksaktualny >= 0 && indeksaktualny < zdjecia.length){
                        zdjecie.setImageResource(zdjecia[indeksaktualny]);
                    }
                }

            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        switch2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                if (b) {
                    mejn.setBackgroundColor(getResources().getColor(R.color.niebieski));
                } else {
                    mejn.setBackgroundColor(getResources().getColor(R.color.green));

                }
            }
        });

        lewo.setOnClickListener(v -> {
            if (indeksaktualny > 0) {
                indeksaktualny--;

            } else {
                indeksaktualny = 3;
            }
            ustawObrazek();

        });
        prawo.setOnClickListener(v -> {
            if (indeksaktualny < zdjecia.length - 1) {
                indeksaktualny++;

            } else {
                indeksaktualny = 0;
            }
            ustawObrazek();

        });


    }
    private void ustawObrazek() {
        zdjecie.setImageResource(zdjecia[indeksaktualny]);
    }

    }
