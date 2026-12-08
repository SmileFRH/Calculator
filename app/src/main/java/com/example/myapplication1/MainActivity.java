package com.example.myapplication1;

import androidx.appcompat.app.AlertDialog;
import java.util.ArrayList;
import org.mariuszgromada.math.mxparser.*;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("expression", answer.getText().toString());
    }

    private void addDigit(String dih) {
        boolean addDot=false;
        if (dih.equals(".")) {
            boolean searching=true;
            for (int i=answer.getText().toString().length()-1; i>=0 && searching; i--){
                char checkDot=answer.getText().toString().charAt(i);
                switch(checkDot) {
                    case '.': searching=false; addDot=false; break;
                    case '+': case '*': case '/': case '-': case '^': addDot=true; searching=false; break;
                    default: addDot=true;
                }
            }
        }
        if(answer.getText().toString().equals("0")){
            answer.setText(dih);
        }
        else{
            if (!dih.equals(".")||addDot) {
                answer.append(dih);
            }
        }
    }

    private void addOperator(String dih) {
        boolean addOperator=false;
        char checkDot=answer.getText().toString().charAt(answer.getText().toString().length()-1);
        switch(checkDot) {
            case '+': case '*': case '/': case '-': case '^': break;
            default: addOperator=true; break;
        }
        if(answer.getText().toString().equals("0")){
            answer.setText(dih);
        }
        else {
            if (addOperator) {
                answer.append(dih);
            }
        }
    }

    private void addHardOperator(String dih) {
        boolean addHardOperator=false;
        char checkDot=answer.getText().toString().charAt(answer.getText().toString().length()-1);
        switch(checkDot) {
            case 'n': case 's': case 'g': case '!': break;
            default: addHardOperator=true; break;
        }
        if(answer.getText().toString().equals("0")){
            answer.setText(dih);
        }
        else {
            if (addHardOperator) {
                answer.append(dih);
            }
        }
    }

    private TextView answer;
    private ArrayList<String> history= new ArrayList<>();
    boolean startNewDigit=true;
//    private Button button5;
//    private Button button7;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

//        Button buttonC;

        answer=findViewById(R.id.display);
        if (savedInstanceState != null) {
            answer.setText(savedInstanceState.getString("expression"));
        }
        Button buttonC=findViewById(R.id.buttonC);
        Button button_eq=findViewById(R.id.button_eq);
        Button button_open=findViewById(R.id.button_open);
        Button button_close=findViewById(R.id.button_close);
//        Button button_sqrt=findViewById(R.id.button_sqrt);
//        Button button_fact=findViewById(R.id.button_fact);
//        Button button_log=findViewById(R.id.button_log);
        Button button_zap=findViewById(R.id.button_zap);
//        Button button_sin=findViewById(R.id.button_sin);
//        Button button_cos=findViewById(R.id.button_cos);
//        Button button_tg=findViewById(R.id.button_tg);
//        Button button_ctg=findViewById(R.id.button_ctg);
        Button button_delete=findViewById(R.id.button_delete);
        Button button_history=findViewById(R.id.button_history);

        int[] buttonID={
                R.id.button0,
                R.id.button1,
                R.id.button2,
                R.id.button3,
                R.id.button4,
                R.id.button5,
                R.id.button6,
                R.id.button7,
                R.id.button8,
                R.id.button9,
                R.id.button_dot
        };

        int[] operatorID={
                R.id.button_plus,
                R.id.button_slash,
                R.id.button_minus,
                R.id.button_multiply,
                R.id.button_power,
//                R.id.button_sqrt
        };

        int[] hardOperatorID={
                R.id.button_sin,
                R.id.button_cos,
                R.id.button_tg,
                R.id.button_ctg,
                R.id.button_log,
                R.id.button_fact,
                R.id.button_sqrt
        };

        View.OnClickListener digitListener= v -> {
            Button button=(Button) v;
            addDigit(button.getText().toString());
        };

        View.OnClickListener operatorListener= v -> {
            Button button=(Button) v;
            addOperator(button.getText().toString());
        };

        View.OnClickListener hardOperatorListener= v -> {
            Button button=(Button) v;
            addHardOperator(button.getText().toString());
        };

        for (int id : buttonID) {
            Button button = findViewById(id);
            button.setOnClickListener(digitListener);
        }

        for (int id : operatorID) {
            Button button = findViewById(id);
            button.setOnClickListener(operatorListener);
        }

        for (int id : hardOperatorID) {
            Button button = findViewById(id);
            button.setOnClickListener(hardOperatorListener);
        }

        buttonC.setOnClickListener(v -> {
           answer.setText("0");
           startNewDigit=true;
        });

        button_open.setOnClickListener(v -> {
            if (answer.getText().toString().equals("0")) {
                answer.setText("(");
            } else {
                answer.append("(");
            }
            startNewDigit = false;
        });

        button_close.setOnClickListener(v -> {
            answer.append(")");
            startNewDigit=false;
        });

        button_delete.setOnClickListener(v -> {
            String text=answer.getText().toString();
            if (!text.isEmpty()) {
                answer.setText(text.substring(0, text.length()-1));
            }
            if (answer.length()==0){
                answer.setText("0");
            }
            startNewDigit = false;
        });

//        button_fact.setOnClickListener(v -> {
//            answer.append("!");
//            startNewDigit=false;
//        });

//        button_sqrt.setOnClickListener(v -> {
//            if (answer.getText().toString().equals("0")) {
//                answer.setText("sqrt(");
//            } else {
//                answer.append("sqrt(");
//            }
//            startNewDigit = false;
//        });

//        button_log.setOnClickListener(v -> {
//            if (answer.getText().toString().equals("0")) {
//                answer.setText("log(");
//            } else {
//                answer.append("log(");
//            }
//            startNewDigit = false;
//        });

        button_zap.setOnClickListener(v -> {
            if (answer.getText().toString().equals("0")) {
                answer.setText(",");
            } else {
                answer.append(",");
            }
            startNewDigit = false;
        });

        button_eq.setOnClickListener(v -> {
            mXparser.setDegreesMode();
            String firstPart = answer.getText().toString();
            Expression expression = new Expression(answer.getText().toString());
            double result = expression.calculate();
            boolean operatorLast=false;
            char checkOperatorLast=answer.getText().toString().charAt(answer.getText().toString().length()-1);
            switch(checkOperatorLast) {
                case '+': case '-': case '*': case '/': case '^': operatorLast=true; break;
                default: operatorLast=false; break;
            }
            if (Double.isNaN(result) || Double.isInfinite(result) || !expression.checkSyntax() || operatorLast) {
                answer.setText("Памылка");
            }
            else {
                answer.setText(String.valueOf(result));
                history.add(firstPart + "=" + result);
            }
        });

        button_history.setOnClickListener(v -> {
            String[] historyArray = history.toArray(new String[0]);
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Гісторыя аперацый");

            if (history.size() == 0) {
                builder.setTitle("Гісторыі няма");
            }
            else {
                builder.setItems(historyArray, null);
            }
            builder.show();
        });
//        button_eq.setOnClickListener(v -> {
//            answer.setText("OTWeT");
//            startNewDigit=false;
//        });
//        button5.setOnClickListener(v-> {
//            addDigit("5");
//        });
//        button7.setOnClickListener(v-> {
//            addDigit("7");
//        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}