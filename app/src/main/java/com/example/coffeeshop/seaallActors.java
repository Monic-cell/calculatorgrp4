package com.example.coffeeshop;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class seaallActors extends AppCompatActivity {

    ListView listView;
    Bean bean;

    List<Bean> allactors;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seaall_actors);

        listView=findViewById(R.id.listview);
        allactors=new ArrayList<Bean>();
        addelement();

        Adapter Adapter = new Adapter(allactors, getApplicationContext());
        listView.setAdapter(Adapter);

    }

    private void addelement() {
        allactors.add(new  Bean("a","b","c","d"));
        allactors.add(new  Bean("ab","bc","cd","de"));
    }
}