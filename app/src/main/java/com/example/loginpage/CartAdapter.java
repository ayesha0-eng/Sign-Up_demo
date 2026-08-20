package com.example.loginpage;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.cardview.widget.CardView;

import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {


    ArrayList<cart> list;

    public CartAdapter(@NonNull ArrayList<cart> list) {
        this.list = list;
    }


    @NonNull
    @Override
    public CartAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_card_xml, parent, false);
        return new ViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull CartAdapter.ViewHolder holder, int position) {
        cart model = list.get(position);
        holder.image.setImageResource(model.getImage());
        holder.name.setText(model.getName());
        holder.price.setText("$" + model.getPrice());
        holder.weight.setText(model.getWeight() + " Ibs");
        holder.num.setText(String.valueOf(model.getNum()));
        holder.plus.setOnClickListener(v -> {

            model.setNum(model.getNum() + 1);

            holder.num.setText(String.valueOf(model.getNum()));

        });

        holder.subtract.setOnClickListener(v -> {

            if (model.getNum() > 1) {

                model.setNum(model.getNum() - 1);

                holder.num.setText(String.valueOf(model.getNum()));
            }

        });
        holder.delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int position = holder.getAdapterPosition();
                SharedPreferences sp = v.getContext().getSharedPreferences("data",android.content.Context.MODE_PRIVATE);
                sp.edit().putBoolean(list.get(position).getHeartKey(),false).apply();
                list.remove(position);
                notifyItemRemoved(position);
            }
        });
        if (model.isShowDelete()) {
            holder.card.setTranslationX(-80);
        } else {
            holder.card.setTranslationX(0);
        }

    }

//        public void removeItem ( int position){
//            list.remove(position);
//            notifyItemRemoved(position);




    @Override
    public int getItemCount() {
        return list.size();
    }




    public static   class ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout deleteLayout;
        CardView card;
        Button checkout;
        ImageView image,delete,arrow;
        TextView price, weight, name;
        TextView plus, num, subtract;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
           arrow=itemView.findViewById(R.id.arrow);
            card=itemView.findViewById(R.id.card);
            delete = itemView.findViewById(R.id.delete);
            deleteLayout = itemView.findViewById(R.id.deleteLayout);
            delete = itemView.findViewById(R.id.delete);
            image = itemView.findViewById(R.id.image);
            name = itemView.findViewById(R.id.name);
            price = itemView.findViewById(R.id.price);
            weight = itemView.findViewById(R.id.weight);
           checkout=itemView.findViewById(R.id.checkout);

            plus = itemView.findViewById(R.id.plus);
            subtract = itemView.findViewById(R.id.subtract);
            num = itemView.findViewById(R.id.num);
        }
    }
}
