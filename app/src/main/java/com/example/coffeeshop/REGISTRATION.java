package com.example.coffeeshop;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;

public class REGISTRATION extends AppCompatActivity {
    EditText fname;
    EditText LASTNAME;
    EditText EMAIL;
    EditText phone;
    Button register;
    RadioGroup gender;
    RadioButton male, female;
    String strGENDER, strFIRSTNAME, strLASTNAME, strEMAIL, strPHONENUMBER;

    Bean bean;
        @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);
        phone = findViewById(R.id.PHONENUMBER);
        fname = findViewById(R.id.FIRSTNAME);
        LASTNAME = findViewById(R.id.LASTNAME);
        EMAIL = findViewById(R.id.EMAIL);
        register = findViewById(R.id.SUBMIT);
        //gender = findViewById(R.id.GENDER);


        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                strFIRSTNAME = fname.getText().toString();
                Toast.makeText(getApplicationContext(), strFIRSTNAME, Toast.LENGTH_LONG).show();
                fname.setText("");


                bean = new Bean(strFIRSTNAME,strLASTNAME,strEMAIL,strPHONENUMBER,strGENDER);

               
                 connectingToFirebase(bean);

            }
        });





        }

    private void connectingToFirebase(Bean bean) {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = database.getReference(strPHONENUMBER);

        myRef.setValue(bean);
    }
    }



















