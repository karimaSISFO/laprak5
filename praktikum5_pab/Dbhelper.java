package com.example.praktikum5_pab;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "db_mhs";
    public static final int DATABASE_VERSION = 1;

    public DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE tb_mhs(" +
                "stb TEXT PRIMARY KEY, " +
                "nama TEXT, " +
                "angkatan TEXT)";

        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS tb_mhs");
        onCreate(db);
    }

    public void insertData(Mahasiswa mhs) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("stb", mhs.getStb());
        values.put("nama", mhs.getNama());
        values.put("angkatan", mhs.getAngkatan());

        db.insert("tb_mhs", null, values);
        db.close();
    }

    public void editData(Mahasiswa mhs) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("nama", mhs.getNama());
        values.put("angkatan", mhs.getAngkatan());

        db.update("tb_mhs", values, "stb=?",
                new String[]{mhs.getStb()});

        db.close();
    }

    public void hapusData(String stb) {
        SQLiteDatabase db = this.getWritableDatabase();

        db.delete("tb_mhs", "stb=?", new String[]{stb});
        db.close();
    }

    public ArrayList<Mahasiswa> getArrListMhs() {
        ArrayList<Mahasiswa> arrMhs = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM tb_mhs", null);

        if (cursor.moveToFirst()) {
            do {
                Mahasiswa mhs = new Mahasiswa();

                mhs.setStb(cursor.getString(0));
                mhs.setNama(cursor.getString(1));
                mhs.setAngkatan(cursor.getString(2));

                arrMhs.add(mhs);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return arrMhs;
    }
}