package com.example.logcat;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Corrected Log statements
        Log.d("Test", "test Log");

        String TAG = "First Log";
        Log.d(TAG, "My First Log Message");
    }
}
