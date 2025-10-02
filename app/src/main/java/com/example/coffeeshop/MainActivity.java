package com.example.coffeeshop;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


    }
    public void PROFILE(View view){
        //Toast.makeText(getApplicationContext(), "PROFILE clicked", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(getApplicationContext(), REGISTRATION.class);
        startActivity(intent);
    }
    public void EMAIL(View view){
        Toast.makeText(getApplicationContext(), "EMAIL clicked", Toast.LENGTH_SHORT).show();

    }
}

