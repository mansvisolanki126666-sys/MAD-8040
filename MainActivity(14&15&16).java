package com.example.lab141516;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    CheckBox cbtnBadminton, cbtnFootBall, cbtnBasketBall;
    TextView resultCbtn, resultRbtn, resultRG;
    RadioButton male, female, other;
    Button btnCboxRes, btnRbtnRes, btnRGRes;
    RadioGroup rg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnCboxRes = findViewById(R.id.btncbnres);
        btnRbtnRes = findViewById(R.id.btnRbtnres);
        cbtnBadminton = findViewById(R.id.checkBadminton);
        cbtnFootBall = findViewById(R.id.checkFootball);
        cbtnBasketBall = findViewById(R.id.checkBasketBall);
        resultCbtn = findViewById(R.id.txtCBMresult);

        male = findViewById(R.id.rdMale);
        female = findViewById(R.id.rdFemale);
        other = findViewById(R.id.rdOther);
        resultRbtn = findViewById(R.id.txtGenderResult);

        rg = findViewById(R.id.rggroupBtn);
        resultRG = findViewById(R.id.rgResult);
        btnRGRes = findViewById(R.id.rgBtnRes);


        btnRGRes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedRGId = rg.getCheckedRadioButtonId();
                if (selectedRGId == -1) {
                    resultRG.setText("Selected Gender: None");
                } else {
                    RadioButton selected = findViewById(selectedRGId);
                    resultRG.setText("Selected Gender: " + selected.getText().toString());
                }
            }
        });


        btnCboxRes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<String> selectedHobbies = new ArrayList<>();
                if (cbtnBadminton.isChecked()) {
                    selectedHobbies.add("Badminton");
                }
                if (cbtnFootBall.isChecked()) {
                    selectedHobbies.add("Football");
                }
                if (cbtnBasketBall.isChecked()) {
                    selectedHobbies.add("BasketBall");
                }

                if (selectedHobbies.isEmpty()) {
                    resultCbtn.setText("Selected hobbies: None");
                } else {
                    resultCbtn.setText("Selected hobbies: " + String.join(", ", selectedHobbies));
                }
            }
        });


        btnRbtnRes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String resRadio = "Selected gender: ";
                if (male.isChecked()) {
                    resRadio += "Male";
                } else if (female.isChecked()) {
                    resRadio += "Female";
                } else if (other.isChecked()) {
                    resRadio += "Other";
                } else {
                    resRadio += "None";
                }
                resultRbtn.setText(resRadio);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
