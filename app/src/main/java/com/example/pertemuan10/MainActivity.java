package com.example.pertemuan10;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editKode, editNama, editHarga, editStok;
    private DatabaseHandler dbHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHandler = new DatabaseHandler(this);

        editKode = findViewById(R.id.editKode);
        editNama = findViewById(R.id.editNama);
        editHarga = findViewById(R.id.editHarga);
        editStok = findViewById(R.id.editStok);

        Button btnSimpan = findViewById(R.id.btnSimpan);
        Button btnLihat = findViewById(R.id.btnLihat);

        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String kode = editKode.getText().toString();
                String nama = editNama.getText().toString();
                String hargaStr = editHarga.getText().toString();
                String stokStr = editStok.getText().toString();

                if (kode.isEmpty() || nama.isEmpty() || hargaStr.isEmpty() || stokStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show();
                    return;
                }

                int harga = Integer.parseInt(hargaStr);
                int stok = Integer.parseInt(stokStr);

                Barang barang = new Barang(kode, nama, harga, stok);
                dbHandler.tambahBarang(barang);

                Toast.makeText(MainActivity.this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show();
                clearForm();
            }
        });

        btnLihat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ListBarangActivity.class);
                startActivity(intent);
            }
        });
    }

    private void clearForm() {
        editKode.setText("");
        editNama.setText("");
        editHarga.setText("");
        editStok.setText("");
        editKode.requestFocus();
    }
}
