package com.example.coffeeshop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;

public class cartsregistration extends AppCompatActivity {

    EditText firstname, lastname, email, phone, address;

    Button register, order, submit;

    String FIRSTNAME, LASTNAME, EMAIL, PHONENUMBER, ADDRESS;


    Bean2 bean;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cartsregistration);

        firstname = findViewById(R.id.FIRSTNAME);
        lastname = findViewById(R.id.LASTNAME);
        email = findViewById(R.id.EMAIL);
        phone = findViewById(R.id.PHONENUMBER);
        address = findViewById(R.id.ADDRESS);
        register = findViewById(R.id.submit);


        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent Intent=new Intent(cartsregistration.this, cartsregistration.class);

                submit.getText().toString();
                Toast.makeText(getApplicationContext(), "submitted successfully", Toast.LENGTH_LONG).show();

                bean = new Bean2(firstname, lastname, email, phone, address);


                connectingToFirebase(bean);


            }

            private void connectingToFirebase(Bean2 bean) {

                FirebaseDatabase database = FirebaseDatabase.getInstance();
                DatabaseReference myRef = database.getReference("order");

                myRef.setValue(bean);
            }
        });

    }

}