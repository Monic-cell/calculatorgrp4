package com.example.coffeeshop;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;

public class dashboard extends AppCompatActivity {
    ImageView send;
    EditText phonenumber;
    TextView txtname, txtemail, txtphone;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        txtname = findViewById(R.id.name);
        txtemail = findViewById(R.id.EMAIL);
        txtphone = findViewById(R.id.PHONENUMBER);


        phonenumber = findViewById(R.id.editText);

        send = findViewById(R.id.search);

        send.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                retrieveFromFirebase();

            }
        });

    }

    private void retrieveFromFirebase() {
        String strphone = phonenumber.getText().toString().trim();
        Toast.makeText(getApplicationContext(), strphone, Toast.LENGTH_SHORT).show();

        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = database.getReference(strphone);


// Read from the database
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                Bean results = dataSnapshot.getValue(Bean.class);

                String name = results.getFIRSTNAME() + " " + results.getLASTNAME();
                String email = results.getEMAIL();
                String phone = results.getPHONEBUMBER();
                txtname.setText(name);
                txtemail.setText(email);
                txtphone.setText(phone);

LinearLayout layout1= findViewById(R.id.layout1);
LinearLayout layout2 = findViewById(R.id.layout2);
                layout1.setVisibility(View.GONE);
                layout2.setVisibility(View.VISIBLE);

            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value

            }
        });
    }
}


