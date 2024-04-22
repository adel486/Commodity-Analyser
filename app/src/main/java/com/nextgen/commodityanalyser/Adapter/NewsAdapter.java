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

import com.bumptech.glide.Glide;
import com.nextgen.commodityanalyser.GlobalPreference;
import com.nextgen.commodityanalyser.ModelClass.NewsModelClass;
import com.nextgen.commodityanalyser.NewsDetailsActivity;
import com.nextgen.commodityanalyser.R;

import java.util.ArrayList;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.MyViewHolder>{



    ArrayList<NewsModelClass> list;
    Context context;
    String ip;

    public NewsAdapter(ArrayList<NewsModelClass> list, Context context) {
        this.list = list;
        this.context = context;

        GlobalPreference globalPreference = new GlobalPreference(context);
        ip = globalPreference.getIP();
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.raw_news,parent,false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        NewsModelClass newsList = list.get(position);
        holder.headingTV.setText(newsList.getHeadline());

        Glide.with(context).load("http://" + ip +"/commodity_analyser/news_tbl/uploads/" + newsList.getImage()).into(holder.newsIV);

        holder.newsCV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(context, NewsDetailsActivity.class);
                intent.putExtra("nid",newsList.getId());
                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView headingTV;
        TextView descTV;
        ImageView newsIV;
        CardView newsCV;

        public MyViewHolder(@NonNull View itemview) {
            super(itemview);

            headingTV = itemview.findViewById(R.id.newsHeadingTextView);
            newsIV = itemview.findViewById(R.id.newsImageView);
            newsCV = itemview.findViewById(R.id.card_news);
        }
    }
}
