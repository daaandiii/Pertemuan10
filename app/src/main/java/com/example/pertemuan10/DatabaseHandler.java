package com.example.pertemuan10;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler extends SQLiteOpenHelper {

    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "inventory";
    private static final String TABLE_BARANG = "barang";

    private static final String KEY_KODE = "kode_barang";
    private static final String KEY_NAMA = "nama_barang";
    private static final String KEY_HARGA = "harga_barang";
    private static final String KEY_STOK = "jumlah_stok";

    public DatabaseHandler(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_BARANG + "("
                + KEY_KODE + " TEXT PRIMARY KEY,"
                + KEY_NAMA + " TEXT,"
                + KEY_HARGA + " INTEGER,"
                + KEY_STOK + " INTEGER" + ")";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BARANG);
        onCreate(db);
    }

    // CREATE
    public void tambahBarang(Barang barang) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_KODE, barang.getKodeBarang());
        values.put(KEY_NAMA, barang.getNamaBarang());
        values.put(KEY_HARGA, barang.getHargaBarang());
        values.put(KEY_STOK, barang.getJumlahStok());
        db.insert(TABLE_BARANG, null, values);
        db.close();
    }

    // READ ALL
    public List<Barang> getAllBarang() {
        List<Barang> listBarang = new ArrayList<>();
        String query = "SELECT * FROM " + TABLE_BARANG;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Barang barang = new Barang();
                barang.setKodeBarang(cursor.getString(0));
                barang.setNamaBarang(cursor.getString(1));
                barang.setHargaBarang(cursor.getInt(2));
                barang.setJumlahStok(cursor.getInt(3));
                listBarang.add(barang);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return listBarang;
    }

    // UPDATE
    public void updateBarang(Barang barang) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NAMA, barang.getNamaBarang());
        values.put(KEY_HARGA, barang.getHargaBarang());
        values.put(KEY_STOK, barang.getJumlahStok());
        db.update(TABLE_BARANG, values, KEY_KODE + " = ?",
                new String[]{barang.getKodeBarang()});
        db.close();
    }

    // DELETE
    public void deleteBarang(String kodeBarang) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_BARANG, KEY_KODE + " = ?",
                new String[]{kodeBarang});
        db.close();
    }
}
