package com.example.firstapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // This runs when the button is clicked
    public void btnClick(View view) {
        Log.i("ButtonClick", "btnClick method called");

        // Get value from EditText
        EditText dollarAmount = findViewById(R.id.dAmount);
        String dollarString = dollarAmount.getText().toString();

        if (dollarString.isEmpty()) {
            Toast.makeText(this, "Please enter amount in dollars", Toast.LENGTH_SHORT).show();
            return;
        }

        // ✅ Use primitive 'float' instead of 'Float' to avoid "type may be primitive"
        float dollarValue = Float.parseFloat(dollarString);

        // Conversion rate (example: 1 USD = 165.77 PKR)
        float pkrValue = 165.77f * dollarValue;

        // Show result
        Toast.makeText(this, "PKR = " + pkrValue, Toast.LENGTH_LONG).show();
    }
}
