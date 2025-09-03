package com.example.spiner;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    Spinner sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        sp = findViewById(R.id.spin);

//        ini adalah array list
        List<String> item = new ArrayList<String>();

//        setelah array kita tambahkan item
        item.add("indonesia");
        item.add("Malaysya");
        item.add("timortimur");
        item.add("papua nigini");
        ArrayAdapter<String> data = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,item);
//        Adapter ini akan mengubah ArrayList menjadi View yang bisa ditampilkan di Spinner.
        data.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp.setAdapter(data);//fungsinya menampilkan item di dalam spinner



    }
    // disini kita  akan membuat fungsi
    public void tampilaitem(View view){
        Toast.makeText(this,"negara mu adalah"+sp.getSelectedItem().toString(),Toast.LENGTH_LONG).show();
//        Toast.makeText(this,+sp.getSelectedItemPosition()+"",Toast.LENGTH_LONG).show(); (ini kalau ingin toast nya dalam betuk array nya dan array itu di mulai dari 0)

    }

}