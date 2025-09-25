package com.example.lab1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Display a message in the log
        Log.d("MyTag", "Hello, World!");

        // 2. Variables and control flow
        String name = "Alice";
        int age = 17;

        if (age < 18) {
            Log.d("MyTag", name + " is a minor.");
        } else {
            Log.d("MyTag", name + " is an adult.");
        }

        // 3. Array example
        int[] numbers = {10, 20, 30, 40, 50};
        for (int i = 0; i < numbers.length; i++) {
            Log.d("MyTag", "Array element " + i + ": " + numbers[i]);
        }

        // 4. Method call
        int result = addNumbers(7, 5);
        Log.d("MyTag", "Sum: " + result);
    }

    // Method to add two integers
    public int addNumbers(int a, int b) {
        return a + b;
    }
}
