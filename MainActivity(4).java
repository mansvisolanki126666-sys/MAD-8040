package com.example.p9simplecalcu;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        result=findViewById(R.id.txtresult);
        findViewById(R.id.btnAdd).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Inside click +", Toast.LENGTH_SHORT).show();
                calculate("+");
            }

        });

        findViewById(R.id.btnsub).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Inside click +", Toast.LENGTH_SHORT).show();
                calculate("-");
            }

        });
        findViewById(R.id.btnmul).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Inside click +", Toast.LENGTH_SHORT).show();
                calculate("*");
            }

        });
        findViewById(R.id.btndiv).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Inside click +", Toast.LENGTH_SHORT).show();
                calculate("/");
            }
        });
        findViewById(R.id.btnmod).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Inside click +", Toast.LENGTH_SHORT).show();
                calculate("%");
            }
        });
        findViewById(R.id.clear).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1.setText("");
                num2.setText("");
                result.setText("Result:");
            }

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void calculate(String operator){
        String first=num1.getText().toString().trim();
        String second=num2.getText().toString().trim();

        double a=Double.parseDouble(first);
        double b=Double.parseDouble(second);
        double answer=0;

        switch (operator){
            case"+":
                answer=a+b;
                break;
            case"-":
                answer=a-b;
                break;
            case"*":
                answer=a*b;
                break;
            case"/":
                answer=a/b;
                break;
            case"%":
                answer=a%b;
                break;

        }
        result.setText("Result:"+answer);

    }
}