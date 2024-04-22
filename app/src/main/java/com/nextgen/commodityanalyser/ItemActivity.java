package com.nextgen.commodityanalyser;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.nfc.Tag;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;

import java.util.HashMap;
import java.util.Map;

public class ItemActivity extends AppCompatActivity {

    private static String TAG = "ItemActivity";

    TextView productNameTV;
    EditText productPriceET;
    EditText productQuantityET;
    ImageView productIV;
    Button updateBT;

    private ImageView backIV;
    private TextView appBarTV;
    String itemId,itemName, itemQuantity, itemPrice,itemImage;


    private GlobalPreference globalPreference;
    private String ip,uid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item);

        globalPreference = new GlobalPreference(this);
        ip = globalPreference.getIP();
        uid = globalPreference.getID();

        backIV = findViewById(R.id.BackImageButton);
        appBarTV = findViewById(R.id.appBarTitle);
        appBarTV.setText("Update Product");

        backIV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(ItemActivity.this,HomeActivity.class);
                startActivity(intent);
                finish();
            }
        });

        itemId = getIntent().getStringExtra("itemId");
        itemName = getIntent().getStringExtra("itemName");
        itemPrice = getIntent().getStringExtra("itemPrice");
        itemQuantity = getIntent().getStringExtra("itemQuantity");
        itemImage = getIntent().getStringExtra("itemImage");

        productNameTV = findViewById(R.id.productNameTextView);
        productPriceET = findViewById(R.id.productPriceEditText);
        productQuantityET = findViewById(R.id.productQuantityEditText);
        productIV = findViewById(R.id.productImageView);
        updateBT = findViewById(R.id.updateButton);

        productNameTV.setText(itemName);
        productPriceET.setText(itemPrice);
        productQuantityET.setText(itemQuantity);


        if (!itemImage.equals("")){

            Glide.with(getApplicationContext())
                    .load("http://" + ip +"/commodity_analyser/item_tbl/uploads/" + itemImage)
                    .into(productIV);
        }

        updateBT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                updateProduct();
            }
        });

    }

    private void updateProduct() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, "http://"+ ip +"/commodity_analyser/api/updateItem.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                if (response.equals("success")){

                    Toast.makeText(ItemActivity.this, "Updated Successfully", Toast.LENGTH_LONG).show();

                    Intent intent = new Intent(ItemActivity.this,HomeActivity.class);
                    startActivity(intent);
                }
                else{
                    Toast.makeText(ItemActivity.this,""+response,Toast.LENGTH_SHORT).show();
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                Log.d(TAG,"onErrorResponse:"+error);
            }
        }){
            @Override
            @Nullable
            protected Map<String,String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<>();
                params.put("itemId",itemId);
                params.put("itemPrice",productPriceET.getText().toString());
                params.put("itemQuantity",productQuantityET.getText().toString());
                return params;
            }
        };
        RequestQueue requestQueue = Volley.newRequestQueue(ItemActivity.this);
        requestQueue.add(stringRequest);

    }
}