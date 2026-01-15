package com.example.pertemuan10;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailBarangActivity extends AppCompatActivity {

    private EditText editKode, editNama, editHarga, editStok;
    private DatabaseHandler dbHandler;
    private String kodeBarang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_barang);

        dbHandler = new DatabaseHandler(this);

        editKode = findViewById(R.id.editKode);
        editNama = findViewById(R.id.editNama);
        editHarga = findViewById(R.id.editHarga);
        editStok = findViewById(R.id.editStok);

        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnHapus = findViewById(R.id.btnHapus);

        // Ambil data dari intent
        kodeBarang = getIntent().getStringExtra("kode");
        String nama = getIntent().getStringExtra("nama");
        int harga = getIntent().getIntExtra("harga", 0);
        int stok = getIntent().getIntExtra("stok", 0);

        // Tampilkan data
        editKode.setText(kodeBarang);
        editNama.setText(nama);
        editHarga.setText(String.valueOf(harga));
        editStok.setText(String.valueOf(stok));

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nama = editNama.getText().toString();
                int harga = Integer.parseInt(editHarga.getText().toString());
                int stok = Integer.parseInt(editStok.getText().toString());

                Barang barang = new Barang(kodeBarang, nama, harga, stok);
                dbHandler.updateBarang(barang);

                Toast.makeText(DetailBarangActivity.this, "Data berhasil diupdate!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        btnHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dbHandler.deleteBarang(kodeBarang);
                Toast.makeText(DetailBarangActivity.this, "Data berhasil dihapus!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
