package com.example.caculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivityTask1 extends AppCompatActivity {

    private TextInputEditText editText;

    private String operator = "";
    private boolean isResultDisplayed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_task1);
        setTitle("Task 1 - Calculator");

        editText = findViewById(R.id.text_input_edit_text);

        setupNumberButtons();
        setupOperatorButtons();

        findViewById(R.id.button11).setOnClickListener(v -> calculateResult()); // =
        findViewById(R.id.button16).setOnClickListener(v -> clearAll());        // C
        findViewById(R.id.button17).setOnClickListener(v -> deleteLastChar());  // D
    }

    private void setupNumberButtons() {
        int[] numberBtnIds = {
                R.id.button,   // 0
                R.id.button2,  // 1
                R.id.button3,  // 2
                R.id.button4,  // 3
                R.id.button5,  // 4
                R.id.button6,  // 5
                R.id.button7,  // 6
                R.id.button8,  // 7
                R.id.button9,  // 8
                R.id.button10  // 9
        };

        for (int id : numberBtnIds) {
            findViewById(id).setOnClickListener(v -> {
                Button button = (Button) v;
                appendToInput(button.getText().toString());
            });
        }
    }

    private void setupOperatorButtons() {
        findViewById(R.id.button15).setOnClickListener(v -> appendOperator("+"));
        findViewById(R.id.button14).setOnClickListener(v -> appendOperator("-"));
        findViewById(R.id.button13).setOnClickListener(v -> appendOperator("*"));
        findViewById(R.id.button12).setOnClickListener(v -> appendOperator("/"));
    }

    private void appendToInput(String value) {
        if (isResultDisplayed) {
            showToast("Press C to start a new calculation.");
            return;
        }

        editText.append(value);
        editText.setSelection(editText.getText().length());
    }

    private void appendOperator(String op) {
        String input = getInput();

        if (isResultDisplayed) {
            showToast("Invalid Input");
            return;
        }

        if (input.isEmpty()) {
            showToast("Please enter a number first!");
            return;
        }

        if (!operator.isEmpty()) {
            showToast("Only one operator is allowed!");
            return;
        }

        operator = op;
        editText.append(op);
        editText.setSelection(editText.getText().length());
    }

    private void calculateResult() {
        try {
            String input = getInput();

            if (operator.isEmpty()) {
                showToast("Please select an operator!");
                return;
            }

            int operatorIndex = input.indexOf(operator);

            if (operatorIndex == -1 || operatorIndex == input.length() - 1) {
                showToast("Please complete the expression!");
                return;
            }

            double firstNum = Double.parseDouble(input.substring(0, operatorIndex));
            double secondNum = Double.parseDouble(input.substring(operatorIndex + 1));

            double result;

            switch (operator) {
                case "+":
                    result = firstNum + secondNum;
                    break;

                case "-":
                    result = firstNum - secondNum;
                    break;

                case "*":
                    result = firstNum * secondNum;
                    break;

                case "/":
                    if (secondNum == 0) {
                        showToast("Cannot divide by zero!");
                        return;
                    }
                    result = firstNum / secondNum;
                    break;

                default:
                    showToast("Invalid operator!");
                    return;
            }

            editText.setText(input + "=" + formatResult(result));
            editText.setSelection(editText.getText().length());

            isResultDisplayed = true;
            operator = "";

        } catch (Exception e) {
            showToast("Invalid expression!");
        }
    }

    private void deleteLastChar() {
        if (isResultDisplayed) {
            showToast("Invalid Input");
            return;
        }

        String input = getInput();

        if (input.isEmpty()) return;

        String lastChar = input.substring(input.length() - 1);

        if (lastChar.equals("+") || lastChar.equals("-") ||
                lastChar.equals("*") || lastChar.equals("/")) {
            operator = "";
        }

        editText.setText(input.substring(0, input.length() - 1));
        editText.setSelection(editText.getText().length());
    }

    private void clearAll() {
        editText.setText("");
        operator = "";
        isResultDisplayed = false;
    }

    private String getInput() {
        return editText.getText() == null ? "" : editText.getText().toString();
    }

    private String formatResult(double result) {
        if (result == (long) result) {
            return String.valueOf((long) result);
        }
        return String.valueOf(result);
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}