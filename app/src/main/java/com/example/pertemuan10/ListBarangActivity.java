package com.example.pertemuan10;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class ListBarangActivity extends AppCompatActivity {

    private DatabaseHandler dbHandler;
    private List<Barang> listBarang;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_barang);

        dbHandler = new DatabaseHandler(this);
        listView = findViewById(R.id.listView);

        loadData();

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Barang barang = listBarang.get(position);
                Intent intent = new Intent(ListBarangActivity.this, DetailBarangActivity.class);
                intent.putExtra("kode", barang.getKodeBarang());
                intent.putExtra("nama", barang.getNamaBarang());
                intent.putExtra("harga", barang.getHargaBarang());
                intent.putExtra("stok", barang.getJumlahStok());
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        listBarang = dbHandler.getAllBarang();
        BarangAdapter adapter = new BarangAdapter();
        listView.setAdapter(adapter);
    }

    private class BarangAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return listBarang.size();
        }

        @Override
        public Object getItem(int position) {
            return listBarang.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = getLayoutInflater().inflate(R.layout.item_barang, parent, false);
            }

            Barang barang = listBarang.get(position);

            TextView txtKode = convertView.findViewById(R.id.txtKode);
            TextView txtNama = convertView.findViewById(R.id.txtNama);
            TextView txtHarga = convertView.findViewById(R.id.txtHarga);
            TextView txtStok = convertView.findViewById(R.id.txtStok);

            txtKode.setText(barang.getKodeBarang());
            txtNama.setText(barang.getNamaBarang());
            txtHarga.setText("Rp " + barang.getHargaBarang());
            txtStok.setText("Stok: " + barang.getJumlahStok());

            return convertView;
        }
    }
}
