package com.example.mydataapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Dashboard extends AppCompatActivity {
    Button logoutBtn, addBtn;
    EditText editNim, editNama, editProdi, editKelas, editAlamat, editEmail;
    ListView listData;
    ArrayList<String> arrayList;
    ArrayAdapter<String> adapter;
    SharedPreferences sharedPreferences;
    public static final String MyPREFERENCES = "mypreference";
    public static final String nim = "keyNim";
    public static final String nama = "keyNama";
    public static final String prodi = "keyProdi";
    public static final String kelas = "keyKelas";
    public static final String alamat = "keyAlamat";
    public static final String email = "keyEmail";
    public static final String IS_LOGGED_IN = "isLoggedIn";

    public void successLogout(){
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(IS_LOGGED_IN, false);
        editor.commit();
        Toast.makeText(this, "Anda Berhasil Logout", Toast.LENGTH_SHORT).show();
        Intent intentDashboard = new Intent(Dashboard.this, MainActivity.class);
        startActivity(intentDashboard);
        finish();
    }

    public void showEmptyError(){
        Toast.makeText(this, "Semua Data wajib terisi", Toast.LENGTH_SHORT).show();
    }

    public void inputSuccess() {
        String nimData = editNim.getText().toString();
        String namaData = editNama.getText().toString();
        String prodiData = editProdi.getText().toString();
        String kelasData = editKelas.getText().toString();
        String alamatData = editAlamat.getText().toString();
        String emailData = editEmail.getText().toString();

        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(nim, nimData);
        editor.putString(nama, namaData);
        editor.putString(prodi, prodiData);
        editor.putString(kelas, kelasData);
        editor.putString(alamat, alamatData);
        editor.putString(email, emailData);
        editor.commit();
        Toast.makeText(Dashboard.this, "Data Berhasil Disimpan", Toast.LENGTH_LONG).show();
        viewList();
    }

    private void viewList(){
        arrayList.clear();
        String nimData = sharedPreferences.getString(nim, "Tidak ada data");
        String namaData = sharedPreferences.getString(nama, "Tidak ada data");
        String prodiData = sharedPreferences.getString(prodi, "Tidak ada data");
        String kelasData = sharedPreferences.getString(kelas, "Tidak ada data");
        String alamatData = sharedPreferences.getString(alamat, "Tidak ada data");
        String emailData = sharedPreferences.getString(email, "Tidak ada data");

        arrayList.add("NIM: " + nimData);
        arrayList.add("Nama: " + namaData);
        arrayList.add("Prodi: " + prodiData);
        arrayList.add("Kelas: " + kelasData);
        arrayList.add("Alamat: " + alamatData);
        arrayList.add("Email: " + emailData);
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editNim = (EditText) findViewById(R.id.nim);
        editNama = (EditText) findViewById(R.id.nama);
        editProdi = (EditText) findViewById(R.id.prodi);
        editKelas = (EditText) findViewById(R.id.kelas);
        editAlamat = (EditText) findViewById(R.id.alamat);
        editEmail = (EditText) findViewById(R.id.email);
        addBtn = (Button) findViewById(R.id.add);
        sharedPreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        addBtn.setOnClickListener(v -> {
            String nimData = editNim.getText().toString();
            String namaData = editNama.getText().toString();
            String prodiData = editProdi.getText().toString();
            String kelasData = editKelas.getText().toString();
            String alamatData = editAlamat.getText().toString();
            String emailData = editEmail.getText().toString();

            if (nimData.isEmpty() || namaData.isEmpty() || prodiData.isEmpty() || kelasData.isEmpty() || alamatData.isEmpty() || emailData.isEmpty()){
                showEmptyError();
            } else {
                inputSuccess();
            }
        });

        listData = findViewById(R.id.list);
        arrayList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, arrayList);

        viewList();

        listData.setAdapter(adapter);

        logoutBtn = (Button) findViewById(R.id.logout);
        logoutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                successLogout();
            }
        });

    }
}