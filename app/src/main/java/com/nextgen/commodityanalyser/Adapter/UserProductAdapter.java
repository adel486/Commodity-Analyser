package com.nextgen.commodityanalyser.Adapter;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.nextgen.commodityanalyser.GlobalPreference;
import com.nextgen.commodityanalyser.HomeActivity;
import com.nextgen.commodityanalyser.ItemActivity;
import com.nextgen.commodityanalyser.ItemFragment;
import com.nextgen.commodityanalyser.LoginActivity;
import com.nextgen.commodityanalyser.ModelClass.ItemModelClass;
import com.nextgen.commodityanalyser.ModelClass.UserProductModelClass;
import com.nextgen.commodityanalyser.R;
import com.nextgen.commodityanalyser.RegisterActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class UserProductAdapter extends RecyclerView.Adapter<UserProductAdapter.MyViewHolder>{

    ArrayList<UserProductModelClass> list;
    Context context;
    String ip;

    public UserProductAdapter(ArrayList<UserProductModelClass> list, Context context) {
        this.list = list;
        this.context = context;

        GlobalPreference globalPreference = new GlobalPreference(context);
        ip = globalPreference.getIP();
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.raw_products,parent,false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        UserProductModelClass itemList = list.get(position);
        holder.itemNameTV.setText(itemList.getName());
        holder.itemPriceTV.setText("₹ "+itemList.getPrice());
        holder.itemQuantityTV.setText(itemList.getQuantity());

        Glide.with(context).load("http://" + ip +"/commodity_analyser/item_tbl/uploads/" + itemList.getImage()).into(holder.itemIV);

        holder.deleteIV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

               // Toast.makeText(context, "delete "+itemList.getId(), Toast.LENGTH_SHORT).show();

                showAlert(itemList.getId());
            }
        });

        holder.productCV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(context, ItemActivity.class);
                intent.putExtra("itemId",itemList.getId());
                intent.putExtra("itemName",itemList.getName());
                intent.putExtra("itemQuantity",itemList.getQuantity());
                intent.putExtra("itemPrice",itemList.getPrice());
                intent.putExtra("itemImage",itemList.getImage());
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
        ImageView deleteIV;
        CardView productCV;
        public MyViewHolder(@NonNull View itemview) {
            super(itemview);

            itemNameTV = itemview.findViewById(R.id.userItemNameTextView);
            itemPriceTV = itemview.findViewById(R.id.userItemPriceTextView);
            itemQuantityTV = itemview.findViewById(R.id.userItemQuantityTextView);
            itemIV = itemview.findViewById(R.id.userItemImageView);
            deleteIV = itemview.findViewById(R.id.deleteItemImageView);
            productCV = itemview.findViewById(R.id.card_product);

        }
    }

    //fn to open alert dialog
    private void showAlert(String itemId) {

        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(context);
        alertDialogBuilder.setMessage("Are you Sure to Delete?");
        alertDialogBuilder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                deleteItem(itemId);
            }
        });
        alertDialogBuilder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int i) {
                dialog.dismiss();
            }
        });

        AlertDialog alertDialog = alertDialogBuilder.create();
        alertDialog.show();
    }

    private void deleteItem(String itemId) {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ ip +"/commodity_analyser/api/deleteItem.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                if (response.equals("success")){

                    Toast.makeText(context, "Item Deleted", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(context, HomeActivity.class);
                    context.startActivity(intent);
                }
                else{
                    Toast.makeText(context,""+response,Toast.LENGTH_SHORT).show();
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(context,""+error,Toast.LENGTH_SHORT).show();
            }
        }){
            @Override
            @Nullable
            protected Map<String,String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<>();
                params.put("itemId",itemId);
                return params;
            }
        };
        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }
}
