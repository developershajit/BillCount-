package com.arman.billcount;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LeapYear extends AppCompatActivity {

  TextView TvDisplay;
  Button button;
  EditText edLeap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.leap_year_layout);

        //================ Sefarate Activity StatusBar Color Change Code Start ===================

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {

            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.LightBlue));
        }
        //================ Sefarate Activity StatusBar Color Change Code End ===================


     //================ Porichoy porbo Start Now =====================================
        button = findViewById(R.id.button);
        TvDisplay = findViewById(R.id.TvDisplay);
        edLeap = findViewById(R.id.edLeap);



        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String snumber = edLeap.getText().toString();

                if (snumber.length() > 0) {


                    int year = Integer.parseInt(snumber);

                    if (year%400==0) TvDisplay.setText(year+" a Leap Year");

                     else if (year%4==0 && 100!=0) TvDisplay.setText(year+" a Leap Year");

                     else TvDisplay.setText(year+" Not a Leap Year");

                } else{
                    TvDisplay.setText("Please Enter the Year");
                    edLeap.setError("Please Enter the Year");
                }





            }
        });


    }
}