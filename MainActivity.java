package com.example.xinchao;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button nutThoat;
    Button nutChao;
    EditText edSayHi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Mapping cac ID tu XML vao Java
        nutThoat = findViewById(R.id.btnThoat);
        nutChao = findViewById(R.id.btnChao);
        edSayHi = findViewById(R.id.edHienChaoHoi);

        // Xu ly su kien nut Thoat
        nutThoat.setOnClickListener(v -> finish());

        // Xu ly su kien nut Xin chao
        nutChao.setOnClickListener(v -> {
            String ten = edSayHi.getText().toString().trim();

            if (ten.isEmpty()) {
                Toast.makeText(
                    MainActivity.this,
                    "Vui long nhap ten!",
                    Toast.LENGTH_SHORT
                ).show();
            } else {
                Toast.makeText(
                    MainActivity.this,
                    "Xin chao, " + ten + "!",
                    Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
