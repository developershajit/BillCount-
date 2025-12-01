package com.arman.billcount;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    RelativeLayout page1,page2,page3,page4;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ============== Porichoy porbo sesh kora holo =======================
        page1 = findViewById(R.id.page1);
        page2 = findViewById(R.id.page2);
        page3 = findViewById(R.id.page3);
        page4 = findViewById(R.id.page4);



     // +++++++++++++++++++++++++++ All Page On Click Kora Hoyche++++++++++++++++++++++++

        page1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent Divisible = new Intent(MainActivity.this,DivisibleActivity.class);
               startActivity(Divisible);

            }
        });


        page2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent Lep_Year = new Intent(MainActivity.this, LeapYear.class);
                startActivity(Lep_Year);
            }
        });


        page3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent Gpa = new Intent(MainActivity.this, com.arman.billcount.Gpa.class);
                startActivity(Gpa);
            }
        });

        page4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent Elecricity_Bill = new Intent(MainActivity.this, com.arman.billcount.Elecricity_Bill.class);
                startActivity(Elecricity_Bill);
            }
        });





    }
}