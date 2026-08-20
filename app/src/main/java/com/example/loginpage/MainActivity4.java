package com.example.loginpage;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.annotation.NonNull;

import java.util.ArrayList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;

public class MainActivity4 extends AppCompatActivity {
    RecyclerView recyclerView;
    ImageView arrow;
    Button checkout;
     ArrayList<cart>list;
   CartAdapter adapter;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main4);
        arrow=findViewById(R.id.arrow);
        checkout = findViewById(R.id.checkout);

        recyclerView = findViewById(R.id.recyclerView);

        list = new ArrayList<>();
        SharedPreferences sp = getSharedPreferences("data", MODE_PRIVATE);
        System.out.println(sp.getBoolean("heart", false));

        if (sp.getBoolean("heart1", false)) {
            list.add(new cart(R.drawable.broccoli,
                    "Fresh Broccoli",
                    2.22,
                    1.50,
                    1,
                    "heart1"
            ));
        }

        if (sp.getBoolean("heart4", false)) {
            list.add(new cart(R.drawable.grapes,
                    "Black Grapes",
                    2.22,
                    5.0,
                    1,
                    "heart4"
            ));
        }
        if (sp.getBoolean("heart5", false)) {
            list.add(new cart(R.drawable.aocado,
                    "Avocado",
                    2.22,
                    1.50,
                    1,
                    "heart5"
                    ));
        }
        if (sp.getBoolean("heart2", false)) {
            list.add(new cart(R.drawable.pineapple,
                    "Pineapple",
                    2.22,
                    1.50,
                    1,
                    "heart2"
            ));
        }

        if (sp.getBoolean("heart", false)) {
            list.add(new cart(R.drawable.peach,
                    "Peach",
                    2.22,
                    1.50,
                    1,
                    "heart"
            ));
        }

        if (sp.getBoolean("heart3", false)) {
            list.add(new cart(R.drawable.pomegranate,
                    "Pomegranate",
                    2.22,
                    1.50,
                    1,
                    "heart3"
            ));
        }


        adapter = new CartAdapter(list);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        ItemTouchHelper.SimpleCallback simpleCallback =
                new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {

                    Paint paint = new Paint();

                    @Override
                    public boolean onMove(@NonNull RecyclerView recyclerView,
                                          @NonNull RecyclerView.ViewHolder viewHolder,
                                          @NonNull RecyclerView.ViewHolder target) {
                        return false;
                    }

                    @Override
                    public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {

                        int position = viewHolder.getAdapterPosition();

                        list.get(position).setShowDelete(true);

                        adapter.notifyItemChanged(position);
                    }

                    @Override
                    public void onChildDraw(@NonNull Canvas c,
                                            @NonNull RecyclerView recyclerView,
                                            @NonNull RecyclerView.ViewHolder viewHolder,
                                            float dX,
                                            float dY,
                                            int actionState,
                                            boolean isCurrentlyActive) {

                        View itemView = viewHolder.itemView;

                        paint.setColor(Color.RED);

                        c.drawRect(
                                itemView.getRight() + dX,
                                itemView.getTop(),
                                itemView.getRight(),
                                itemView.getBottom(),
                                paint
                        );

                        Drawable icon = ContextCompat.getDrawable(MainActivity4.this, R.drawable.delete);

                        if (icon != null) {
                            int margin = 40;

                            int iconLeft = itemView.getRight() - margin - icon.getIntrinsicWidth();
                            int iconRight = itemView.getRight() - margin;
                            int iconTop = itemView.getTop() +
                                    (itemView.getHeight() - icon.getIntrinsicHeight()) / 2;
                            int iconBottom = iconTop + icon.getIntrinsicHeight();

                            icon.setBounds(iconLeft, iconTop, iconRight, iconBottom);
                            icon.draw(c);
                        }

                        super.onChildDraw(c, recyclerView, viewHolder, dX, dY,
                                actionState, isCurrentlyActive);
                    }
                };

        ItemTouchHelper helper = new ItemTouchHelper(simpleCallback);
        helper.attachToRecyclerView(recyclerView);




     arrow.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Intent intent = new Intent(MainActivity4.this, MainActivity3.class);
            startActivity(intent);
        }
    });
     checkout.setOnClickListener(new View.OnClickListener() {
         @Override
         public void onClick(View v) {
             Intent intent=new Intent(MainActivity4.this, MainActivity5.class);
             startActivity(intent);
         }
     });
}
}





