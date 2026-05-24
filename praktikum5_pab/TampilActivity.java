package com.example.praktikum5_pab;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TableLayout;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class TampilActivity extends AppCompatActivity {

//    ListView tbMhs;
    Button btnHapus;
    TableLayout tbMhs;
    DbHelper dbHelper;

    ArrayList<Mahasiswa> arrMhs;
    ArrayList<String> listData;

    String stb = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tampil);

        tbMhs = findViewById(R.id.tb_mahasiswa);
        btnHapus = findViewById(R.id.btn_hapus);


        dbHelper = new DbHelper(this);

        tampilTabelMhs();

        tbMhs.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent,
                                    View view,
                                    int position,
                                    long id) {

                Mahasiswa mhs = arrMhs.get(position);

                Intent intent = new Intent();

                intent.putExtra("stb", mhs.getStb());
                intent.putExtra("nama", mhs.getNama());
                intent.putExtra("angkatan", mhs.getAngkatan());

                setResult(RESULT_OK, intent);
                finish();
            }
        });

        tbMhs.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent,
                                           View view,
                                           int position,
                                           long id) {

                Mahasiswa mhs = arrMhs.get(position);
                stb = mhs.getStb();

                return false;
            }
        });

        btnHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dbHelper.hapusData(stb);
                tampilTabelMhs();
            }
        });
    }

    public void tampilTabelMhs() {

        arrMhs = dbHelper.getArrListMhs();
        listData = new ArrayList<>();
        for (int i = 0; i < arrMhs.size(); i++) {

            String data = arrMhs.get(i).getStb() + " - " +
                    arrMhs.get(i).getNama() + " - " +
                    arrMhs.get(i).getAngkatan();

            listData.add(data);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listData
        );

        tbMhs.setAdapter(adapter);
    }
}
