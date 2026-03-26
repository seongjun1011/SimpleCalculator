package kr.ac.kopo.simplecalculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edit1, edit2;
    Button btnPlus, btnMinus, btnMultiply, btnDivide, btnMod;

    TextView text_result;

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
        edit1 = findViewById(R.id.edit1);
        edit2 = findViewById(R.id.edit2);

        btnPlus = findViewById(R.id.btn_plus);
        btnMinus = findViewById(R.id.btn_minus);
        btnMultiply = findViewById(R.id.btn_multiply);
        btnDivide = findViewById(R.id.btn_divide);
        btnMod = findViewById(R.id.btn_mod);

        btnPlus.setOnClickListener(btnListener);
        btnMinus.setOnClickListener(btnListener);
        btnMultiply.setOnClickListener(btnListener);
        btnDivide.setOnClickListener(btnListener);
        btnMod.setOnClickListener(btnListener);

        text_result = findViewById(R.id.text_result);

    }

    View.OnClickListener btnListener = new View.OnClickListener() {
        @SuppressLint("DefaultLocale")
        @Override
        public void onClick(View v) {
            Button eBtn = (Button) v;
            String str1 = edit1.getText().toString();
            String str2 = edit2.getText().toString();
            if (str1.equals("") || str2.equals("")){
                Toast.makeText(getApplicationContext(), "숫자가 입력되지 않았습니다.", Toast.LENGTH_SHORT).show();
                return;
            }


            double inputNum1 = Double.parseDouble(str1);
            double inputNum2 = Double.parseDouble(str2);

            double result = 0;
            if(eBtn == btnPlus) {
                result = inputNum1 + inputNum2;
            } else if (eBtn == btnMinus) {
                result = inputNum1 - inputNum2;
            } else if (eBtn == btnMultiply) {
                result = inputNum1 * inputNum2;
            } else if (eBtn == btnDivide) {
                if (inputNum2 == 0) {
                    Toast.makeText(getApplicationContext(), "0으로 나누면 안됩니다.", Toast.LENGTH_SHORT).show();
                    return;
                }
                result = inputNum1 / inputNum2;
            } else {
                if (inputNum2 == 0) {
                    Toast.makeText(getApplicationContext(), "0으로 나누면 안됩니다.", Toast.LENGTH_SHORT).show();
                    return;
                }
                result = inputNum1 % inputNum2;
            }
            text_result.setText(String.format("계산 결과: %3f", result));
        }
    };
}