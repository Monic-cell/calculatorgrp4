package com.example.coffeeshop;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;

public class Carts extends AppCompatActivity {

    CheckBox tablet1, iphone1, laptop1;
    Button order;

    Bean2 bean;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carts);

        order = findViewById(R.id.order);

        tablet1 = findViewById(R.id.tablet1);
        iphone1 =  findViewById(R.id.iphone1);
        laptop1 = findViewById(R.id.laptop1);

        order.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (tablet1.isChecked()) {
                    Toast.makeText(getApplicationContext(), "Tablet ordered", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(getApplicationContext(), cartsregistration.class);
                    startActivity(intent);
                } else if (iphone1.isChecked()) {
                    Toast.makeText(getApplicationContext(), "iPhone ordered", Toast.LENGTH_SHORT).show();
                } else if (laptop1.isChecked()) {
                    Toast.makeText(getApplicationContext(), "Laptop ordered", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getApplicationContext(), "Please select an item", Toast.LENGTH_SHORT).show();
                }
                bean = new Bean2(tablet1,iphone1,laptop1);


                connectingToFirebase(bean);


            }

        });

    }
    private void connectingToFirebase(Bean2 bean) {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = database.getReference("order");

        myRef.push().setValue(bean);


    }


}
