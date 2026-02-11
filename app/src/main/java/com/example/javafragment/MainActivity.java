package com.example.javafragment;

import android.os.Bundle;
import android.text.NoCopySpan;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void goToFirstFragment(View view){
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        FirstFragment firstFragment = new FirstFragment();
        //fragmentTransaction.add(R.id.frameLayout,firstFragment).commit(); // frameLayout'u firstFragment ile doldur
        fragmentTransaction.replace(R.id.frameLayout,firstFragment).commit(); // yukarıdakinde yazılar üst üste biniyordu
    }

    public void goToSecondFragment(View view){
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        SecondFragment secondFragment = new SecondFragment();
        //fragmentTransaction.add(R.id.frameLayout,secondFragment).commit();
        fragmentTransaction.replace(R.id.frameLayout,secondFragment).commit();
    }
}
