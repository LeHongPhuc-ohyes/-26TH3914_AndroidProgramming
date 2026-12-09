package com.example.mssvandroidprogramming;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvTitle;
    private Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTitle = findViewById(R.id.tvTitle);
        btnStart = findViewById(R.id.btnStart);

        btnStart.setOnClickListener(view ->
                tvTitle.setText(R.string.welcome_message)
        );
    }
}
