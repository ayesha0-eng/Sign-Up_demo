package com.example.loginpage;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
EditText emails,passwords,Name,confirm;
Button login;
//ImageView iv;
    TextView Sign;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        emails=findViewById(R.id.emails);
        Name=findViewById(R.id.Name);
        passwords=findViewById(R.id.passwords);
        confirm=findViewById(R.id.confirm);
        login=findViewById(R.id.login);
        Sign=findViewById(R.id.Sign);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity2.this, "sign up successfully"
                        , Toast.LENGTH_SHORT).show();
                new Handler().postDelayed(()->{
                Intent intent=new Intent(MainActivity2.this, MainActivity.class) ;
                startActivity(intent);
                    },2000);
                }});


             Sign.setOnClickListener(new View.OnClickListener() {
                 @Override
                 public void onClick(View v) {
                     Intent intent=new Intent(MainActivity2.this, MainActivity.class) ;
                     startActivity(intent);
                 }
             });


            }

        }
