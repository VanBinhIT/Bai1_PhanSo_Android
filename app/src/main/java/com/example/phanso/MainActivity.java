package com.example.phanso;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {
    private EditText edtTu1_103, edtMau1_103, edtTu2_103, edtMau2_103;
    private Button btnCong103, btnTru103, btnNhan103, btnChia103, btnToiGian103;
    private TextView tvKetQua103;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtTu1_103 = findViewById(R.id.edtTu1_103);
        edtMau1_103 = findViewById(R.id.edtMau1_103);
        edtTu2_103 = findViewById(R.id.edtTu2_103);
        edtMau2_103 = findViewById(R.id.edtMau2_103);

        btnCong103 = findViewById(R.id.btnCong103);
        btnTru103 = findViewById(R.id.btnTru103);
        btnNhan103 = findViewById(R.id.btnNhan103);
        btnChia103 = findViewById(R.id.btnChia103);
        btnToiGian103 = findViewById(R.id.btnToiGian103);

        tvKetQua103 = findViewById(R.id.tvKetQua103);

        btnCong103.setOnClickListener(v -> xuLy("cong"));
        btnTru103.setOnClickListener(v -> xuLy("tru"));
        btnNhan103.setOnClickListener(v -> xuLy("nhan"));
        btnChia103.setOnClickListener(v -> xuLy("chia"));
        btnToiGian103.setOnClickListener(v -> {
            try {
                PhanSo sp1 = taoPhanSoTuInput(edtTu1_103, edtMau1_103);
                sp1.toiGian();
                tvKetQua103.setText("Phân số 1 rút gọn: " + sp1.toString()
                        + (sp1.laToiGian() ? " (tối giản)" : ""));
            } catch (Exception e) {
                tvKetQua103.setText("Lỗi nhập liệu!");
            }
        });
    }

    private void xuLy(String phep) {
        try {
            PhanSo sp1 = taoPhanSoTuInput(edtTu1_103, edtMau1_103);
            PhanSo sp2 = taoPhanSoTuInput(edtTu2_103, edtMau2_103);
            PhanSo spTong;

            switch (phep) {
                case "cong": spTong = sp1.cong(sp2); break;
                case "tru": spTong = sp1.tru(sp2); break;
                case "nhan": spTong = sp1.nhan(sp2); break;
                case "chia": spTong = sp1.chia(sp2); break;
                default: spTong = new PhanSo(); break;
            }

            tvKetQua103.setText("Kết quả: " + spTong.toString()
                    + (spTong.laToiGian() ? " (tối giản)" : ""));
        } catch (Exception e) {
            tvKetQua103.setText("Lỗi nhập liệu!");
        }
    }

    private PhanSo taoPhanSoTuInput(EditText edtTu, EditText edtMau) {
        int tu = Integer.parseInt(edtTu.getText().toString().trim());
        int mau = Integer.parseInt(edtMau.getText().toString().trim());
        return new PhanSo(tu, mau);
    }
}
