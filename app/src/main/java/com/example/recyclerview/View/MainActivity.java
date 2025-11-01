package com.example.recyclerview.View;

import static android.widget.Toast.LENGTH_SHORT;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recyclerview.Adapter.RadioAdapter;
import com.example.recyclerview.Model.Radio;
import com.example.recyclerview.R;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private List<Radio> mRadio ;
    private RecyclerView mRecyclerRadio;
    private RadioAdapter radioAdapter ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        mRadio = new ArrayList<>();
        createHeroList();
        mRecyclerRadio = findViewById(R.id.recyclerHero);
        radioAdapter = new RadioAdapter(mRadio);
        mRecyclerRadio.setLayoutManager(new GridLayoutManager(this,2));
        mRecyclerRadio.setAdapter(radioAdapter);
        radioAdapter.setListener(radio -> {
            for(Radio rdo : mRadio)
            {
                if(rdo.getName().equals(radio.getName()))
                    Toast.makeText(this,"bạn đã click vào radio: "+radio.getName(),Toast.LENGTH_LONG).show();
            }
        });
    }
    private void createHeroList() {
        mRadio.add(new Radio("Obito","Obito, HIEUTHUHAI, DANGRANGTO, BigDaddy",R.drawable.benimaru,R.drawable.rimuru,R.drawable.kaitokid));
        mRadio.add(new Radio("HIEUTHUHAI","HIEUTHUHAI, Sơn Tùng-MTP ,DANGRANGTO, BigDaddy",R.drawable.benimaru,R.drawable.rimuru,R.drawable.kaitokid));
        mRadio.add(new Radio("Sơn Tùng MTP","Sơn Tùng MTP, HIEUTHUHAI, DANGRANGTO, BigDaddy",R.drawable.benimaru,R.drawable.rimuru,R.drawable.kaitokid));
        mRadio.add(new Radio("DANGRANGTO","DANGRANGTO, HIEUTHUHAI, Sơn Tùng-MTP ,BigDaddy",R.drawable.benimaru,R.drawable.rimuru,R.drawable.kaitokid));
        mRadio.add(new Radio("BigDaddy","BigDaddy, HIEUTHUHAI, DANGRANGTO, Obito",R.drawable.benimaru,R.drawable.rimuru,R.drawable.kaitokid));
        mRadio.add(new Radio("Tez","Tez, Sơn Tùng-MTP ,DANGRANGTO, BigDaddy",R.drawable.benimaru,R.drawable.rimuru,R.drawable.kaitokid));
        mRadio.add(new Radio("HURRYKNG","HURRYKNG, HIEUTHUHAI, DANGRANGTO, BigDaddy",R.drawable.benimaru,R.drawable.rimuru,R.drawable.kaitokid));
        mRadio.add(new Radio("Gill","Gill, Sơn Tùng-MTP ,DANGRANGTO, BigDaddy",R.drawable.benimaru,R.drawable.rimuru,R.drawable.kaitokid));
    }
}