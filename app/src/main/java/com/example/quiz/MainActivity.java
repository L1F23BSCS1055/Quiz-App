package com.example.quiz;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btn;
    RadioGroup r1,r2,r3,r4,r5;
    TextView txt;

    int score=0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btn=findViewById(R.id.submit);
        r1=findViewById(R.id.R1);
        r2=findViewById(R.id.R2);
        r3=findViewById(R.id.R3);
        r4=findViewById(R.id.R4);
        r5=findViewById(R.id.R5);
        txt=findViewById(R.id.res);

        btn.setOnClickListener(v -> {
            if (r1.getCheckedRadioButtonId() == R.id.Islamabad) {
                score++;
            }
            if (r2.getCheckedRadioButtonId() == R.id.No) {
                score++;
            }
            if (r3.getCheckedRadioButtonId() == R.id.q182) {
                score++;
            }
            if (r4.getCheckedRadioButtonId() == R.id.qad) {
                score++;
            }
            if (r5.getCheckedRadioButtonId() == R.id.q1947) {
                score++;
            }
            Toast.makeText(MainActivity.this, "Your Score is "+score, Toast.LENGTH_SHORT).show();
            txt.setText("Your Score is "+score);
            score=0;
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}