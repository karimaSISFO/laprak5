package com.example.praktikum5_pab;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etStb, etNama, etAngkatan;
    Button btnSimpan, btnTampil, btnEdit;

    DbHelper dbHelper;

    String stb = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        etStb = findViewById(R.id.et_stb);
        etNama = findViewById(R.id.et_nama);
        etAngkatan = findViewById(R.id.et_angkatan);

        btnSimpan = findViewById(R.id.btn_simpan);
        btnTampil = findViewById(R.id.btn_tampil);
        btnEdit = findViewById(R.id.btn_edit);

        dbHelper = new DbHelper(this);

        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                simpanData();
            }
        });

        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editData();
            }
        });

        btnTampil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,
                        TampilActivity.class);

                startActivityForResult(intent, 1);
            }
        });
    }

    public void clearText() {
        etStb.setText("");
        etNama.setText("");
        etAngkatan.setText("");

        etStb.requestFocus();
    }

    public void simpanData() {

        Mahasiswa mhs = new Mahasiswa();

        mhs.setStb(etStb.getText().toString());
        mhs.setNama(etNama.getText().toString());
        mhs.setAngkatan(etAngkatan.getText().toString());

        dbHelper.insertData(mhs);

        Toast.makeText(this,
                "Data berhasil disimpan",
                Toast.LENGTH_SHORT).show();

        clearText();
    }

    public void editData() {

        Mahasiswa mhs = new Mahasiswa();

        mhs.setStb(etStb.getText().toString());
        mhs.setNama(etNama.getText().toString());
        mhs.setAngkatan(etAngkatan.getText().toString());

        dbHelper.editData(mhs);

        Toast.makeText(this,
                "Data berhasil diubah",
                Toast.LENGTH_SHORT).show();

        clearText();
    }

    @Override
    protected void onActivityResult(int requestCode,
                                    int resultCode,
                                    @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK) {

            etStb.setText(data.getStringExtra("stb"));
            etNama.setText(data.getStringExtra("nama"));
            etAngkatan.setText(data.getStringExtra("angkatan"));
        }
    }
}