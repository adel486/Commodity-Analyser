package com.nextgen.commodityanalyser.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.nextgen.commodityanalyser.ChatActivity;
import com.nextgen.commodityanalyser.GlobalPreference;
import com.nextgen.commodityanalyser.ModelClass.ChatModelClass;
import com.nextgen.commodityanalyser.ModelClass.ItemModelClass;
import com.nextgen.commodityanalyser.R;

import java.util.ArrayList;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.MyViewHolder>{

    ArrayList<ChatModelClass> list;
    Context context;
    String ip,uid;

    public ChatAdapter(ArrayList<ChatModelClass> list, Context context) {
        this.list = list;
        this.context = context;

        GlobalPreference globalPreference = new GlobalPreference(context);
        ip = globalPreference.getIP();
        uid = globalPreference.getID();
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.raw_chat,parent,false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        ChatModelClass chatList = list.get(position);
        holder.nameTV.setText(chatList.getName());

        String iconText = chatList.getName();
        char first = iconText.charAt(0);
        String firstLetter = String.valueOf(first);

        //setting the first letter of user name as icon
        holder.userIconTV.setText(firstLetter);

        holder.chatCV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(context, ChatActivity.class);
                intent.putExtra("sId",chatList.getSid());
                intent.putExtra("sName",chatList.getName());
                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView nameTV;
        TextView userIconTV;
        CardView chatCV;

        public MyViewHolder(@NonNull View itemview) {
            super(itemview);

            nameTV = itemview.findViewById(R.id.cNameTextView);
            userIconTV = itemview.findViewById(R.id.userIconTextView);
            chatCV = itemview.findViewById(R.id.card_chat);
        }
    }
}
