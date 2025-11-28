package com.example.calculatrice1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

import com.example.calculatrice1.R;

public class MainActivity extends AppCompatActivity {

    EditText display;
    String current = "";
    String operator = "";
    double firstNumber = Double.NaN;
    double secondNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.editTextDisplay);

        int[] numberButtons = {R.id.btn0,R.id.btn1,R.id.btn2,R.id.btn3,R.id.btn4,R.id.btn5,R.id.btn6,R.id.btn7,R.id.btn8,R.id.btn9};
        int[] operatorButtons = {R.id.btnPlus,R.id.btnMinus,R.id.btnMultiply,R.id.btnDivide};

        // Gestion des chiffres
        View.OnClickListener numberListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Button b = (Button) view;
                current += b.getText().toString();
                display.setText(current);
            }
        };

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(numberListener);
        }

        // Gestion des opérateurs
        View.OnClickListener opListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Button b = (Button) view;
                if(!Double.isNaN(firstNumber)) {
                    compute();
                } else {
                    firstNumber = Double.parseDouble(current);
                }
                operator = b.getText().toString();
                current = "";
            }
        };

        for (int id : operatorButtons) {
            findViewById(id).setOnClickListener(opListener);
        }

        // Gestion égal
        findViewById(R.id.btnEquals).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                compute();
                operator = "";
                display.setText(String.valueOf(firstNumber));
                current = "";
            }
        });

        // Gestion point
        findViewById(R.id.btnDot).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!current.contains(".")) {
                    current += ".";
                    display.setText(current);
                }
            }
        });
    }

    private void compute() {
        if(current.isEmpty()) return;
        secondNumber = Double.parseDouble(current);

        switch (operator) {
            case "+": firstNumber += secondNumber; break;
            case "−": firstNumber -= secondNumber; break;
            case "×": firstNumber *= secondNumber; break;
            case "÷":
                if(secondNumber != 0) firstNumber /= secondNumber;
                else firstNumber = 0;
                break;
        }
    }
}
