package com.arman.billcount;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Gpa extends AppCompatActivity {

    LinearLayout mylay,mylay2;
    TextView result, resultview,mathgrade,enggrade,biograde,phygrade,chemgrade,resultid;
    EditText edmath, edenglish, edbiology, edphysics, edchemistry;
    float grade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.gpa_layout);

        //==================== Sefaret Acitivity StatusBar Color Changes Code Start =============================

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP){

            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.LightGra));
        }

        // =================================== Porichoy porbo start =====================================
        mylay = findViewById(R.id.mylay);
        mylay2 = findViewById(R.id.mylay2);
        mathgrade = findViewById(R.id.mathgrade);
        enggrade = findViewById(R.id.enggrade);
        biograde = findViewById(R.id.biograde);
        phygrade = findViewById(R.id.phygrade);
        chemgrade = findViewById(R.id.chemgrade);
        resultid = findViewById(R.id.resultid);
        resultview = findViewById(R.id.resultview);
        edmath = findViewById(R.id.edmath);
        edenglish = findViewById(R.id.edenglish);
        edbiology = findViewById(R.id.edbiology);
        edphysics = findViewById(R.id.edphysics);
        edchemistry = findViewById(R.id.edchemistry);
        //=================================== porichoy porbo end =============================================




        resultid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String math, english, biology, physics, chemistry;

                math = edmath.getText().toString();
                english = edenglish.getText().toString();
                biology = edbiology.getText().toString();
                physics = edphysics.getText().toString();
                chemistry = edchemistry.getText().toString();

                if (!math.isBlank() && !english.isBlank() && !biology.isBlank() && !physics.isBlank() && !chemistry.isBlank()) {

                float mathnum,engnum,bionum,phynum,chemnum;

                    mathnum = Float.parseFloat(math);
                    engnum = Float.parseFloat(english);
                    bionum = Float.parseFloat(biology);
                    phynum = Float.parseFloat(physics);
                    chemnum = Float.parseFloat(chemistry);

                    if (mathnum<=100 && engnum<=100 && bionum<=100 && phynum<=100 && chemnum<=100) {

                        mylay2.setVisibility(View.VISIBLE);
                        mylay.setVisibility(View.GONE);
                      //================================================
                        if (mathnum >= 80){
                            mathgrade.setText("A+");
                        }
                        else if (mathnum >=70) mathgrade.setText("A");
                        else if (mathnum >=60) mathgrade.setText("A-");
                        else if (mathnum >=50) mathgrade.setText("B");
                        else if (mathnum >=40) mathgrade.setText("C");
                       else if (mathnum >=33) mathgrade.setText("D");
                        else if (mathnum <=32) mathgrade.setText("F");

                        //================================================

                        if (engnum >=80) enggrade.setText("A+");
                        else if (engnum >=70) enggrade.setText("A");
                        else if (engnum >=60) enggrade.setText("A-");
                        else if (engnum >=50) enggrade.setText("B");
                        else if (engnum >=40) enggrade.setText("C");
                        else if (engnum >=33) enggrade.setText("D");
                        else if (engnum <=32) enggrade.setText("F");
                        //================================================

                        if (bionum >=80) biograde.setText("A+");
                        else if (bionum >=70) biograde.setText("A");
                        else if (bionum >=60) biograde.setText("A-");
                        else if (bionum >=50) biograde.setText("B");
                        else if (bionum >=40) biograde.setText("C");
                        else if (bionum >=33) biograde.setText("D");
                        else if (bionum <=32) biograde.setText("Optional: F");
                        //================================================
                        if (phynum >=80) phygrade.setText("A+");
                        else if (phynum >=70) phygrade.setText("A");
                        else if (phynum >=60) phygrade.setText("A-");
                        else if (phynum >=50) phygrade.setText("B");
                        else if (phynum >=40) phygrade.setText("C");
                        else if (phynum >=33) phygrade.setText("D");
                        else if (phynum <=32) phygrade.setText("F");
                        //================================================
                        if (chemnum >=80) chemgrade.setText("A+");
                        else if (chemnum >=70) chemgrade.setText("A");
                        else if (chemnum >=60) chemgrade.setText("A-");
                        else if (chemnum >= 50) chemgrade.setText("B");
                        else if (chemnum >=40) chemgrade.setText("C");
                        else if (chemnum >=33) chemgrade.setText("D");
                        else if (chemnum <=32) chemgrade.setText("F");

                      //++++++++++++++++++++ All Sbuject Number above 33 Condition calculation Start ++++++++++++++++++++++
                        if (mathnum >= 33 && engnum>=33 && phynum>=33 && chemnum>=33 ) {



                            if (mathnum >= 80) mathgrade.setText("A+");
                            else if (mathnum >=70) mathgrade.setText("A");
                            else if (mathnum >=60) mathgrade.setText("A-");
                            else if (mathnum >=50) mathgrade.setText("B");
                            else if (mathnum >=40) mathgrade.setText("C");
                            else if (mathnum >=33) mathgrade.setText("D");



                            if (engnum >=80) enggrade.setText("A+");
                            else if (engnum >=70) enggrade.setText("A");
                            else if (engnum >=60) enggrade.setText("A-");
                            else if (engnum >=50) enggrade.setText("B");
                            else if (engnum >=40) enggrade.setText("C");
                            else if (engnum >=33) enggrade.setText("D");


                            if (bionum >=80) biograde.setText("A+");
                            else if (bionum >=70) biograde.setText("A");
                            else if (bionum >=60) biograde.setText("A-");
                            else if (bionum >=50) biograde.setText("B");
                            else if (bionum >=40) biograde.setText("C");
                            else if (bionum >=33) biograde.setText("D");


                            if (phynum >=80) phygrade.setText("A+");
                            else if (phynum >=70) phygrade.setText("A");
                            else if (phynum >=60) phygrade.setText("A-");
                            else if (phynum >=50) phygrade.setText("B");
                            else if (phynum >=40) phygrade.setText("C");
                            else if (phynum >=33) phygrade.setText("D");



                            if (chemnum >=80) chemgrade.setText("A+");
                            else if (chemnum >=70) chemgrade.setText("A");
                            else if (chemnum >=60) chemgrade.setText("A-");
                            else if (chemnum >= 50) chemgrade.setText("B");
                            else if (chemnum >=40) chemgrade.setText("C");
                            else if (chemnum >=33) chemgrade.setText("D");

                             //=================== Total Grade Point Calculate Start ====================================

                            //+++++++++++++++++++++++++Function Calculate Code Here++++++++++++++++++++++++++++++++++
                            float grade1 = calculategrade(mathnum);
                            float grade2 = calculategrade(engnum);
                            float grade3 = calculategrade(chemnum);
                            float grade4 = calculategrade(phynum);
                            float grade5 = calculategrade(bionum);

                            //=============== 4th Subject Condition Start ===========================

                             if (grade5>=2.01){

                                  float gradebio4th = grade5-2;

                                 float avarageGradef = (float) ((grade1+grade2+grade3+grade4+gradebio4th)/4.0);

                                 String avarageGrades = String.format("%.2f",avarageGradef);

                                 float avarageGrade = Float.parseFloat(avarageGrades);


                                 if (avarageGrade>=5.00) resultview.setText("Grade: A+\nGPA: 5.00");
                                 else if (avarageGrade>=4.00) resultview.setText("Grade: A\nGPA: "+avarageGrade);
                                 else if (avarageGrade>=3.50) resultview.setText("Grade: A-\nGPA: "+avarageGrade);
                                 else if (avarageGrade>=3.00) resultview.setText("Grade: B\nGPA: "+avarageGrade);
                                 else if (avarageGrade>=2.00) resultview.setText("Grade: C\nGPA: "+avarageGrade);
                                 else if (avarageGrade>=1.00) resultview.setText("Grade: D\nGPA: "+avarageGrade);
                                 //+++++++++++++++++++++++++Function Calculate Code End++++++++++++++++++++++++++++++++++

                                 //=================== Total Grade Point Calculate End ====================================

                             } else {
                                  float gradebio4th = grade5*0;

                                 float avarageGradef = (float) ((grade1+grade2+grade3+grade4+gradebio4th)/4.0);

                                 String avarageGrades = String.format("%.2f",avarageGradef);

                                 float avarageGrade = Float.parseFloat(avarageGrades);


                                 if (avarageGrade>=5.00) resultview.setText("Grade: A+\nGPA: 5.00");
                                 else if (avarageGrade>=4.00) resultview.setText("Grade: A\nGPA: "+avarageGrade);
                                 else if (avarageGrade>=3.50) resultview.setText("Grade: A-\nGPA: "+avarageGrade);
                                 else if (avarageGrade>=3.00) resultview.setText("Grade: B\nGPA: "+avarageGrade);
                                 else if (avarageGrade>=2.00) resultview.setText("Grade: C\nGPA: "+avarageGrade);
                                 else if (avarageGrade>=1.00) resultview.setText("Grade: D\nGPA: "+avarageGrade);
                                 //+++++++++++++++++++++++++Function Calculate Code End++++++++++++++++++++++++++++++++++

                                 //=================== Total Grade Point Calculate End ====================================
                             }
                            //=============== 4th Subject Condition End ===========================






                        } else resultview.setText("Grade: Failed\nGPA: 0.00");

                    }else {
                        edmath.setError("100 Below Marks");
                        edenglish.setError("100 Below Marks");
                        edbiology.setError("100 Below Marks");
                        edphysics.setError("100 Below Marks");
                        edchemistry.setError("100 Below Marks");
                    }

                } else {

                    edmath.setError("Enter Marks");
                    edenglish.setError("Enter Marks");
                    edbiology.setError("Enter Marks");
                    edphysics.setError("Enter Marks");
                    edchemistry.setError("Enter Marks");
                }




            }
        });




    }

    //========================== On Create Bundle on Start==========================
//==================== function to CalculateGrade============================
  private float calculategrade(float marks) {

        float grade;

         if (marks >= 80) {
           grade=5.00f;

      } else if (marks >= 70) {

             grade = (float) (4.00f + ((marks - 70)*0.10));

         } else if (marks >= 60) {

             grade = (float) (3.50f + ((marks - 60)*0.10));

         } else if (marks >= 50) {

             grade = (float) (3.00f + ((marks - 50)*0.05));

         } else if (marks >= 40) {

             grade = (float) (2.00f + ((marks - 40)*0.10));

         } else if (marks >=33) {

             grade = (float) (1.00f + ((marks - 33)*0.14));

         } else grade = 0.00f;

         return grade;

      //==================== function to CalculateGrade============================
  }
  //========================== On Create Bundle on End==========================


    //+++++++++++++ Mylay onBackpressd Method Start +++++++++++++++++++++++++
    @Override
    public void onBackPressed() {

        if (mylay2.getVisibility()==View.VISIBLE){

            mylay2.setVisibility(View.GONE);
            mylay.setVisibility(View.VISIBLE);
        }else {

            super.onBackPressed();
        }

    }
    //+++++++++++++ Mylay onBackpressd Method End +++++++++++++++++++++++++


}