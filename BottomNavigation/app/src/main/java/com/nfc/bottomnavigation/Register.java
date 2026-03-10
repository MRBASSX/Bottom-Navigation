package com.nfc.bottomnavigation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Register extends AppCompatActivity {

    TextView test;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        Intent Register = getIntent();
        String[] MyValue = Register.getStringArrayExtra("key");


        test = findViewById(R.id.testing);

        test.setText(MyValue[0]);


        Toast.makeText(this, MyValue[0], Toast.LENGTH_SHORT).show();


    }
}