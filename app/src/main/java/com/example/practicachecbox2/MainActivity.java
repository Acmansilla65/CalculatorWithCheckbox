package com.example.practicachecbox2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText n1,n2;
    CheckBox c1, c2, c3, c4;
    Button b1;
    TextView t1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        n1=findViewById(R.id.n1);
        n2=findViewById(R.id.n2);

        c1=findViewById(R.id.c1);
        c2=findViewById(R.id.c2);
        c3=findViewById(R.id.c3);
        c4=findViewById(R.id.c4);

        b1=findViewById(R.id.b1);

        t1=findViewById(R.id.t1);
        CheckBox[] checkBoxes = {c1, c2, c3, c4};
        for (CheckBox cb : checkBoxes) {
            cb.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    for (CheckBox other : checkBoxes) {
                        if (other != buttonView) other.setChecked(false);
                    }
                }
            });
        }
    }

    public void calc(View v){
        String a1 = n1.getText().toString().trim();
        String a2 = n2.getText().toString().trim();
        String solucion;
        if (a1.isEmpty() || a2.isEmpty()) {
            Toast.makeText(this, "Introduce ambos valores", Toast.LENGTH_SHORT).show();
        }else{
            double num1, num2, r;
            num1 = Double.parseDouble(a1);
            num2 = Double.parseDouble(a2);
            if (c1.isChecked()) {
                r = num1 + num2;
            } else if (c2.isChecked()) {
                r = num1 - num2;
            } else if (c3.isChecked()) {
                r = num1 * num2;
            } else if (c4.isChecked()) {
                if (num2 == 0) {
                    Toast.makeText(this, "No se puede dividir entre cero", Toast.LENGTH_SHORT).show();
                    return;
                }
                else{
                    r= num1 / num2;
                }
            }else {
                Toast.makeText(this, "Selecciona una operación", Toast.LENGTH_SHORT).show();
                return;
            }
            solucion= "El resultado es " + r;
            t1.setText(solucion);
        }
    }
}