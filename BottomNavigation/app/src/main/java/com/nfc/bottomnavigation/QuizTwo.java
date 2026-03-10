package com.nfc.bottomnavigation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class QuizTwo extends AppCompatActivity {

    TextView textView2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz_two);

        Intent intent = getIntent();
        String fromOne =  intent.getStringExtra("key");
        textView2 = findViewById(R.id.textView2);
        textView2.setText(fromOne);



    }


    public void TwoClick(View view){
        Intent intent = new Intent(this, QuizOne.class);
        intent.putExtra("key","I am Text From Two");
        startActivity(intent);
        finish();
    }
}