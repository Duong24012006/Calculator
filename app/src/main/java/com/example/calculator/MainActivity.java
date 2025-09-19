package com.example.calculator;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView tinhtoan;
    TextView bangtinh;
    String pheptoan = "";

    ImageButton xoahet;
    ImageButton xoamot;
    ImageButton phay;
    ImageButton dapantruoc;
    String [] INPUT ;
    double lastResult = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        tinhtoan = findViewById(R.id.tinhtoan);
        bangtinh = findViewById(R.id.bangtinh);
        xoahet = findViewById(R.id.allclear);
        xoamot = findViewById(R.id.delete);
        phay = findViewById(R.id.dauphay);
       dapantruoc = findViewById(R.id.ans);

        setButton(R.id.so0, "0");
        setButton(R.id.so1, "1");
        setButton(R.id.so2, "2");
        setButton(R.id.so3, "3");
        setButton(R.id.so4, "4");
        setButton(R.id.so5, "5");
        setButton(R.id.so6, "6");
        setButton(R.id.so7, "7");
        setButton(R.id.so8, "8");
        setButton(R.id.so9, "9");

        setButton(R.id.cong,"+");
        setButton(R.id.tru,"-");
        setButton(R.id.nhan,"*");
        setButton(R.id.chia,"/");
        setButton(R.id.giaithua,"!");

        findViewById(R.id.bang).setOnClickListener(v -> {
            String input = tinhtoan.getText().toString();
            double result = ketQua(input);

            lastResult = result;
            bangtinh.setText(String.valueOf(lastResult));
        });


        xoahet.setOnClickListener(v->{
            tinhtoan.setText("");
            bangtinh.setText("");
        });
        xoamot.setOnClickListener(v -> {
            deleteLastChar();
        });

        phay.setOnClickListener(v -> {
            addDot();
        });

        dapantruoc.setOnClickListener(v -> {
            insertAns();
        });

    }

    private void setButton (int id, String text){
        findViewById(id).setOnClickListener(v -> {
            if (!bangtinh.getText().toString().isEmpty()) {
                if ("+-*/".contains(text)) {
                    tinhtoan.setText(bangtinh.getText().toString() + text);
                } else {
                    tinhtoan.setText(text);
                }
                bangtinh.setText("");
            } else {
                tinhtoan.append(text);
            }
        });
    }

    private double ketQua(String INPUT) {
        while (INPUT.contains("!")) {
            int index = INPUT.indexOf("!");

            int start = index - 1;
            while (start >= 0 && Character.isDigit(INPUT.charAt(start))) {
                start--;
            }
            start++;

            String numberStr = INPUT.substring(start, index);
            int number = Integer.parseInt(numberStr);

            long fact = factorial(number);

            INPUT = INPUT.substring(0, start) + fact + INPUT.substring(index + 1);
        }

        if (INPUT.contains("+")) {
            String[] parts = INPUT.split("\\+");
            return Double.parseDouble(parts[0]) + Double.parseDouble(parts[1]);
        } else if (INPUT.contains("-")) {
            String[] parts = INPUT.split("-");
            return Double.parseDouble(parts[0]) - Double.parseDouble(parts[1]);
        } else if (INPUT.contains("*")) {
            String[] parts = INPUT.split("\\*");
            return Double.parseDouble(parts[0]) * Double.parseDouble(parts[1]);
        } else if (INPUT.contains("/")) {
            String[] parts = INPUT.split("/");
            return Double.parseDouble(parts[0]) / Double.parseDouble(parts[1]);
        }

        return Double.parseDouble(INPUT);
    }

        private long factorial(int n) {
        if (n < 0) return -1;
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    private void deleteLastChar() {
        String current = tinhtoan.getText().toString();
        if (!current.isEmpty()) {
            tinhtoan.setText(current.substring(0, current.length() - 1));
        }
    }

    private void addDot() {
        String current = tinhtoan.getText().toString();

        // Nếu rỗng thì thêm "0." cho hợp lệ
        if (current.isEmpty()) {
            tinhtoan.append("0.");
            return;
        }

        // Tìm số hiện tại (sau toán tử gần nhất)
        int lastOp = Math.max(
                Math.max(current.lastIndexOf("+"), current.lastIndexOf("-")),
                Math.max(current.lastIndexOf("*"), current.lastIndexOf("/"))
        );
        String lastNumber = current.substring(lastOp + 1);

        // Chỉ thêm '.' nếu số hiện tại chưa có
        if (!lastNumber.contains(".")) {
            tinhtoan.append(".");
        }
    }


    private void insertAns() {
        String current = tinhtoan.getText().toString();
        if (current.isEmpty()) {
            tinhtoan.setText(String.valueOf(lastResult));
        } else {
            tinhtoan.append(String.valueOf(lastResult));
        }
    }


}