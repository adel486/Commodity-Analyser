package com.nextgen.commodityanalyser;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener{

    BottomNavigationView bottomNavigation;
    Fragment fragment;

    private GlobalPreference globalPreference;
    private String ip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        globalPreference = new GlobalPreference(this);
        ip = globalPreference.getIP();

        displaySelectedScreen(R.id.action_home);

        bottomNavigation = findViewById(R.id.bottomNavigationView);
        bottomNavigation.setOnNavigationItemSelectedListener(this);
    }

    private void displaySelectedScreen(int itemId){

        switch (itemId){
            case R.id.action_home:
                fragment = new HomeFragment();
                break;
            case R.id.action_price:
                fragment = new MarketFragment();
                break;
            case R.id.action_items:
                fragment = new ItemFragment();
                break;
            case R.id.action_chat:
                fragment = new ChatFragment();
                break;
            case R.id.action_news:
                fragment = new NewsFragment();
                break;


        }
        if (fragment != null) {
            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
            ft.replace(R.id.main_container, fragment);
            ft.commit();
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        // Set all icons to their unselected state
        Menu menu = bottomNavigation.getMenu();
        for (int i = 0; i < menu.size(); i++) {
            MenuItem menuItem = menu.getItem(i);
            menuItem.setIcon(getUnselectedIcon(menuItem.getItemId()));
        }

        // Change the selected item's icon to the selected state
        item.setIcon(getSelectedIcon(item.getItemId()));

        displaySelectedScreen(item.getItemId());
        return true;
    }

    // Method to retrieve the unselected icon based on the item id
    private int getUnselectedIcon(int itemId) {
        switch (itemId) {
            case R.id.action_home:
                return R.drawable.ic_home; // Change to your unselected icon resource
            case R.id.action_price:
                return R.drawable.ic_bar_graph;
            case R.id.action_items:
                return R.drawable.ic_commodity; // Change to your unselected icon resource
            case R.id.action_chat:
                return R.drawable.ic_chat;
            case R.id.action_news:
                return R.drawable.ic_newspaper; // Change to your unselected icon resource

            default:
                return 0;
        }
    }

    // Method to retrieve the selected icon based on the item id
    private int getSelectedIcon(int itemId) {
        switch (itemId) {
            case R.id.action_home:
                return R.drawable.ic_home_selected; // Change to your selected icon resource
            case R.id.action_price:
                return R.drawable.ic_bar_graph_selected;
            case R.id.action_items:
                return R.drawable.ic_commodity; // Change to your selected icon resource
            case R.id.action_chat:
                return R.drawable.ic_chat_selected; // Change to your selected icon resource
            case R.id.action_news:
                return R.drawable.ic_newspaper_selected; // Change to your selected icon resource

            default:
                return 0;
        }
    }

    @Override
    public void onBackPressed() {

        new AlertDialog.Builder(HomeActivity.this)
                .setMessage("Are you sure you want to Logout?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        Intent intent = new Intent(HomeActivity.this,MainActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }
}