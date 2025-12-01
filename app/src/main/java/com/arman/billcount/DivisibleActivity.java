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

public class DivisibleActivity extends AppCompatActivity {


    TextView TvDisplay;
    Button button;
    EditText edInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.divisible_layout);


        //===========Sefarat Activity StatusBar Color Add Start ==================================

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP){

            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.LightGreen));
        }
        //===========Sefarat Activity StatusBar Color Add End ==================================



        // =========================== porichoy porbo sesh kora holo ==============================

     TvDisplay = findViewById(R.id.TvDisplay);
     button = findViewById(R.id.button);
     edInput = findViewById(R.id.edInput);



      button.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {

              String sinput = edInput.getText().toString();




              if (sinput.length()>0) {

                  int number = Integer.parseInt(sinput);

                  if (number%5==0 && number%11==0)  {

                      TvDisplay.setText("5 and 11 Devisible");


                  } else {

                      TvDisplay.setText("5 and 11 Not Divisible");

                  }


              } else {
                  edInput.setError("Please Enter the Number");
                  TvDisplay.setText("Please Enter the Number");
              }















          }
      });




    }
}