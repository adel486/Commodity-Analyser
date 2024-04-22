package com.nextgen.commodityanalyser.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.nextgen.commodityanalyser.ChatActivity;
import com.nextgen.commodityanalyser.GlobalPreference;
import com.nextgen.commodityanalyser.ModelClass.ItemModelClass;
import com.nextgen.commodityanalyser.R;

import java.util.ArrayList;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.MyViewHolder>{

    ArrayList<ItemModelClass> list;
    Context context;
    String ip,uid;

    public ItemAdapter(ArrayList<ItemModelClass> list, Context context) {
        this.list = list;
        this.context = context;

        GlobalPreference globalPreference = new GlobalPreference(context);
        ip = globalPreference.getIP();
        uid = globalPreference.getID();
    }


    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.raw_items,parent,false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        ItemModelClass itemList = list.get(position);
        holder.itemNameTV.setText(itemList.getName());
        holder.itemPriceTV.setText("₹ "+itemList.getPrice());
        holder.itemQuantityTV.setText(itemList.getQuantity());

        Glide.with(context).load("http://" + ip +"/commodity_analyser/item_tbl/uploads/" + itemList.getImage()).into(holder.itemIV);


        holder.chatIV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //Toast.makeText(context, "chat "+itemList.getSellerId(), Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(context, ChatActivity.class);
                intent.putExtra("sId",itemList.getSellerId());
                intent.putExtra("sName",itemList.getSupplier_name());
                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView itemNameTV;
        TextView itemPriceTV;
        TextView itemQuantityTV;
        ImageView itemIV;
        ImageView chatIV;
        public MyViewHolder(@NonNull View itemview) {
            super(itemview);

            itemNameTV = itemview.findViewById(R.id.itemNameTextView);
            itemPriceTV = itemview.findViewById(R.id.itemPriceTextView);
            itemQuantityTV = itemview.findViewById(R.id.itemQuantityTextView);
            itemIV = itemview.findViewById(R.id.itemImageView);
            chatIV = itemview.findViewById(R.id.chatImageView);

        }
    }
}
