package com.example.loginpage;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;

import java.util.concurrent.atomic.AtomicBoolean;

public class MainActivity3 extends AppCompatActivity {
ImageView  heart,heart1,heart2,heart3,heart4,heart5;

Button cart;
SharedPreferences sharedPreferences;
    boolean fav=false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        heart = findViewById(R.id.heart);
        heart1 = findViewById(R.id.heart1);
        heart2 = findViewById(R.id.heart2);
        heart3 = findViewById(R.id.heart3);
        heart4 = findViewById(R.id.heart4);
        heart5 = findViewById(R.id.heart5);
        cart = findViewById(R.id.btnCart);


        cart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity3.this, MainActivity4.class);
                startActivity(intent);
            }
        });
        sharedPreferences = getSharedPreferences("data", MODE_PRIVATE);
        if (sharedPreferences.getBoolean("heart", false)) {
            heart.setImageResource(R.drawable.red);
            cart.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#43A047")));
        } else {
            heart.setImageResource(R.drawable.heart);

        }
        heart.setOnClickListener(v -> {
            boolean fav=sharedPreferences.getBoolean("heart",false);
            fav=!fav;
            SharedPreferences.Editor editor=sharedPreferences.edit();
            editor.putBoolean("heart",fav);
            editor.apply();

            if (fav) {
                heart.setImageResource(R.drawable.red);
                cart.setBackgroundTintList(
                        ColorStateList.valueOf(Color.parseColor("#43A047")));
                heart.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#F44336")));

            } else {
                heart.setImageResource(R.drawable.heart);
                cart.setBackgroundTintList(
                        ColorStateList.valueOf(Color.parseColor("#BDBDBD")));

            }
        });


        sharedPreferences=getSharedPreferences("data",MODE_PRIVATE);
        if (sharedPreferences.getBoolean("heart1",false)){
            heart1.setImageResource(R.drawable.red);
            cart.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#43A047")));
        }else{
            heart1.setImageResource(R.drawable.heart);
        }

        heart1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               boolean fav=sharedPreferences.getBoolean("heart1",false);

                fav=!fav;
                SharedPreferences.Editor editor=sharedPreferences.edit();
                editor.putBoolean("heart1",fav);
                editor.apply();
                if (fav){
                    heart1.setImageResource(R.drawable.red);
//                    cart.setBackgroundTintList(
//                            ColorStateList.valueOf(Color.parseColor("#43A047")));

                } else {
                    heart1.setImageResource(R.drawable.heart);
//                    cart.setBackgroundTintList(
//                            ColorStateList.valueOf(Color.parseColor("#BDBDBD")));
//                   heart1.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#F44336")));
                }
                boolean anyHeartSelected =
                        sharedPreferences.getBoolean("heart", false) ||
                                sharedPreferences.getBoolean("heart1", false) ||
                                sharedPreferences.getBoolean("heart2", false) ||
                                sharedPreferences.getBoolean("heart3", false) ||
                                sharedPreferences.getBoolean("heart4", false) ||
                                sharedPreferences.getBoolean("heart5", false);

                if (anyHeartSelected) {
                    cart.setBackgroundTintList(
                            ColorStateList.valueOf(Color.parseColor("#43A047")));
                } else {
                    cart.setBackgroundTintList(
                            ColorStateList.valueOf(Color.parseColor("#BDBDBD")));
                }
            }
        });

        sharedPreferences=getSharedPreferences("data",MODE_PRIVATE);
        if (sharedPreferences.getBoolean("heart2",false)){
          heart2.setImageResource(R.drawable.red);
          cart.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#43A047")));
        }else {
            heart2.setImageResource(R.drawable.heart);
        }
        heart2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
             boolean fav=sharedPreferences.getBoolean("heart2",false);
                fav = !fav;
                SharedPreferences.Editor editor=sharedPreferences.edit();
                editor.putBoolean("heart2",fav);
                editor.apply();
                if (fav) {
                    heart2.setImageResource(R.drawable.red);
//                    cart.setBackgroundTintList(
//                            ColorStateList.valueOf(Color.parseColor("#43A047")));

                } else {
                    heart2.setImageResource(R.drawable.heart);
//                    cart.setBackgroundTintList(
//                            ColorStateList.valueOf(Color.parseColor("#BDBDBD")));
//                    heart2.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#F44336")));
                }
                boolean anyHeartSelected =
                        sharedPreferences.getBoolean("heart", false) ||
                                sharedPreferences.getBoolean("heart1", false) ||
                                sharedPreferences.getBoolean("heart2", false) ||
                                sharedPreferences.getBoolean("heart3", false) ||
                                sharedPreferences.getBoolean("heart4", false) ||
                                sharedPreferences.getBoolean("heart5", false);

                if (anyHeartSelected) {
                    cart.setBackgroundTintList(
                            ColorStateList.valueOf(Color.parseColor("#43A047")));
                } else {
                    cart.setBackgroundTintList(
                            ColorStateList.valueOf(Color.parseColor("#BDBDBD")));
                }
            }
        } );
        sharedPreferences=getSharedPreferences("data",MODE_PRIVATE);
        if (sharedPreferences.getBoolean("heart3",false)){
            heart3.setImageResource(R.drawable.red);
            cart.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#43A047")));

        }
        heart3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean fav=sharedPreferences.getBoolean("heart3",false);

                fav=!fav;
                SharedPreferences.Editor editor=sharedPreferences.edit();
                editor.putBoolean("heart3",fav);
                editor.apply();
                if (fav){
                   heart3.setImageResource(R.drawable.red);
//                    cart.setBackgroundTintList(
//                            ColorStateList.valueOf(Color.parseColor("#43A047")));


                } else {
                    heart3.setImageResource(R.drawable.heart);
//                    cart.setBackgroundTintList(
//                            ColorStateList.valueOf(Color.parseColor("#BDBDBD")));
//                    heart3.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#F44336")));
                }
                boolean anyHeartSelected =
                        sharedPreferences.getBoolean("heart", false) ||
                                sharedPreferences.getBoolean("heart1", false) ||
                                sharedPreferences.getBoolean("heart2", false) ||
                                sharedPreferences.getBoolean("heart3", false) ||
                                sharedPreferences.getBoolean("heart4", false) ||
                                sharedPreferences.getBoolean("heart5", false);

                if (anyHeartSelected) {
                    cart.setBackgroundTintList(
                            ColorStateList.valueOf(Color.parseColor("#43A047")));
                } else {
                    cart.setBackgroundTintList(
                            ColorStateList.valueOf(Color.parseColor("#BDBDBD")));
                }
            }
        });
        sharedPreferences=getSharedPreferences("data",MODE_PRIVATE);
        if (sharedPreferences.getBoolean("heart4",false)){
            heart4.setImageResource(R.drawable.red);
        }else {
            heart4.setImageResource(R.drawable.heart);
        }
        heart4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean fav=sharedPreferences.getBoolean("heart4",false);

                fav=!fav;
                SharedPreferences.Editor editor=sharedPreferences.edit();
                editor.putBoolean("heart4",fav);
                editor.apply();
                if (fav){
                    heart4.setImageResource(R.drawable.red);
//                    cart.setBackgroundTintList(
//                            ColorStateList.valueOf(Color.parseColor("#43A047")));

                } else {
                    heart4.setImageResource(R.drawable.heart);
//                    cart.setBackgroundTintList(
//                            ColorStateList.valueOf(Color.parseColor("#BDBDBD")));
//                    heart4.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#F44336")));
                }
                boolean anyHeartSelected =
                        sharedPreferences.getBoolean("heart", false) ||
                                sharedPreferences.getBoolean("heart1", false) ||
                                sharedPreferences.getBoolean("heart2", false) ||
                                sharedPreferences.getBoolean("heart3", false) ||
                                sharedPreferences.getBoolean("heart4", false) ||
                                sharedPreferences.getBoolean("heart5", false);

                if (anyHeartSelected) {
                    cart.setBackgroundTintList(
                            ColorStateList.valueOf(Color.parseColor("#43A047")));
                } else {
                    cart.setBackgroundTintList(
                            ColorStateList.valueOf(Color.parseColor("#BDBDBD")));
                }
            }
        });
        sharedPreferences=getSharedPreferences("data",MODE_PRIVATE);
        if (sharedPreferences.getBoolean("heart5",false)){
            heart5.setImageResource(R.drawable.red);
            cart.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#43A047")));
        }else{
            heart5.setImageResource(R.drawable.heart);
        }

        heart5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean fav=sharedPreferences.getBoolean("heart5",false);

                fav=!fav;
                SharedPreferences.Editor editor=sharedPreferences.edit();
                editor.putBoolean("heart5",fav);
                editor.apply();
                if (fav){
                    heart5.setImageResource(R.drawable.red);
//                    cart.setBackgroundTintList(
//                            ColorStateList.valueOf(Color.parseColor("#43A047")));

                } else {
                    heart5.setImageResource(R.drawable.heart);
//                    cart.setBackgroundTintList(
//                            ColorStateList.valueOf(Color.parseColor("#BDBDBD")));
//                    heart5.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#F44336")));
                }
                boolean anyHeartSelected =
                        sharedPreferences.getBoolean("heart", false) ||
                                sharedPreferences.getBoolean("heart1", false) ||
                                sharedPreferences.getBoolean("heart2", false) ||
                                sharedPreferences.getBoolean("heart3", false) ||
                                sharedPreferences.getBoolean("heart4", false) ||
                                sharedPreferences.getBoolean("heart5", false);

                if (anyHeartSelected) {
                    cart.setBackgroundTintList(
                            ColorStateList.valueOf(Color.parseColor("#43A047")));
                } else {
                    cart.setBackgroundTintList(
                            ColorStateList.valueOf(Color.parseColor("#BDBDBD")));
                }
            }
        });


    }

}
//#53B175