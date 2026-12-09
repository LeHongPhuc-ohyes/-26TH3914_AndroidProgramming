package com.example.baitth2;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edtSoThuNhat, edtSoThuHai;
    private TextView txtKetQua;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtSoThuNhat = findViewById(R.id.edtSoThuNhat);
        edtSoThuHai = findViewById(R.id.edtSoThuHai);
        txtKetQua = findViewById(R.id.txtKetQua);
    }

    // Hàm được gọi khi người dùng nhấn Button có android:onClick="tinhTong"
    public void tinhTong(View view) {
        String soThuNhat = edtSoThuNhat.getText().toString().trim();
        String soThuHai = edtSoThuHai.getText().toString().trim();

        if (soThuNhat.isEmpty() || soThuHai.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ hai số!", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double a = Double.parseDouble(soThuNhat);
            double b = Double.parseDouble(soThuHai);
            double tong = a + b;

            txtKetQua.setText("Kết quả: " + tong);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Dữ liệu nhập không hợp lệ!", Toast.LENGTH_SHORT).show();
        }
    }

    public void lamMoi(View view) {
        edtSoThuNhat.setText("");
        edtSoThuHai.setText("");
        txtKetQua.setText("Kết quả: ");
        edtSoThuNhat.requestFocus();
    }
}
