package com.nextgen.commodityanalyser;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class NewsDetailsActivity extends AppCompatActivity {

    private static String TAG ="NewsDetailsActivity";

    TextView headingTV;
    TextView descTV;
    ImageView newsIV;

    private GlobalPreference globalPreference;
    private String ip;
    String newsId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_news_details);

        globalPreference = new GlobalPreference(this);
        ip = globalPreference.getIP();

        newsId = getIntent().getStringExtra("nid");

        headingTV = findViewById(R.id.newsHeadlineTextView);
        descTV = findViewById(R.id.newsDescTextView);
        newsIV = findViewById(R.id.newsDetailsImageView);

        getNewsDetails();
    }

    private void getNewsDetails() {

        StringRequest stringRequest = new StringRequest(Request.Method.GET, "http://"+ip+"/commodity_analyser/api/getNewsDetails.php?nid="+newsId, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                Log.d(TAG, "onResponse: "+response);

                if(response.equals("failed")){
                    Toast.makeText(NewsDetailsActivity.this, ""+response, Toast.LENGTH_SHORT).show();
                }
                else{
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray jsonArray = jsonObject.getJSONArray("data");
                        for(int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);
                            String id = object.getString("id");
                            String heading = object.getString("headline");
                            String description = object.getString("description");
                            String image = object.getString("image");

                            if (!image.equals("")) {
                                Glide.with(getApplicationContext())
                                        .load("http://" + ip + "/commodity_analyser/news_tbl/uploads/" + image)
                                        .into(newsIV);
                            }

                            headingTV.setText(heading);
                            descTV.setText(description);


                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d(TAG, "onErrorResponse: "+error);
            }
        });

        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        requestQueue.add(stringRequest);
    }
}