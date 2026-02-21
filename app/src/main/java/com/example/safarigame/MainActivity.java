package com.example.safarigame;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState){
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
    }
}
