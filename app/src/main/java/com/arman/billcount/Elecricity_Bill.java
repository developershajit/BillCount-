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

public class Elecricity_Bill extends AppCompatActivity {

       TextView unitresult;
       EditText edunitInput;
       Button billcountid;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.elecricity_bill_layout);

        //+++++++++++ Safarate Acitivity StatusBar Color Change Code Start ++++++++++++++++++++++++++
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {

            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.purple));
        }
        //++++++++++++++++++++++ Safarate Acitivity StatusBar Color Change Code End ++++++++++++++++++++++++++++++++++++

        //===================================================
         unitresult = findViewById(R.id.unitresult);
         edunitInput = findViewById(R.id.edunitInput);
         billcountid = findViewById(R.id.billcountid);


         billcountid.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {

                String sunit = edunitInput.getText().toString();

                if (!sunit.isBlank()) {

                    float unit1,unit2,unit3,unit4,unit5,totalunit;
                    unit1 = 394.5f;
                    unit2 = 900;
                    unit3 = 759;
                    unit4 = 802;
                    unit5 = 2534;
                    
                    float unit = Float.parseFloat(sunit);

                  //================ Units Count Start =======================================

                    if (unit<=75) totalunit = unit*5.26f;

                      else if (unit<=200) totalunit = unit1+(unit-75)*7.20f;

                      else if (unit<=300) totalunit = unit1+unit2+(unit-200)*7.59f;

                      else if (unit<=400) totalunit = unit1+unit2+unit3+(unit-300)*8.02f;

                      else if (unit<=600) totalunit = unit1+unit2+unit3+unit4+(unit-400)*12.67f;

                      else totalunit =unit1+unit2+unit3+unit4+unit5+(unit-600)*14.61f;

                    totalunit = totalunit+totalunit*0.20f;

                    String sunits = String.format("%.2f",totalunit);

                    totalunit = Float.parseFloat(sunits);

                    unitresult.setText("Electricity Bill = "+ totalunit+" Taka");

                    //========================= Units Bill Count End ===================================

                } else edunitInput.setError("Please Units Input");



             }
         });






    }
}