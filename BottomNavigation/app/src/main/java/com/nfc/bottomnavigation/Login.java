package com.nfc.bottomnavigation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.nfc.bottomnavigation.databinding.ActivityLoginBinding;

public class Login extends AppCompatActivity {


    Button SignIn;

    ConstraintLayout main;

    ActivityLoginBinding binding;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_login);

        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

       SignIn  = binding.SignIn;
     main = binding.main;




//        SignIn = findViewById(R.id.SignIn);
//        main = findViewById(R.id.main);
        main.setBackgroundColor(getResources().getColor(R.color.orange));

        SignIn.setText("Login");

        SignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent intent = new Intent(Login.this, Register.class);
                String[] MyValue = { "Name","age","city"};
                intent.putExtra("key", MyValue);
                startActivity(intent);
            }
        });

    }


//    public void SignIn(View fg) {
//
//
//
//        Intent intent = new Intent(this, MainActivity.class);
//        startActivity(intent);
//
//
//    }


}