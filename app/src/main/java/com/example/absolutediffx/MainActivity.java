package com.example.absolutediffx;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextA, editTextB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextA = findViewById(R.id.editTextA);
        editTextB = findViewById(R.id.editTextB);
        btnCalculate = findViewById(R.id.btnCalculateAbsoluteDiff);
        btnCopy = findViewById(R.id.btnCopyAbsoluteDiff);
        btnShare = findViewById(R.id.btnShareAbsoluteDiff);
        btnReset = findViewById(R.id.btnResetAbsoluteDiff);
        resultCard = findViewById(R.id.resultCardAbsoluteDiffX);
        textResult = findViewById(R.id.textAbsoluteDiffResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAbsoluteDiff();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateAbsoluteDiff() {
        String aStr = editTextA.getText().toString().trim();
        String bStr = editTextB.getText().toString().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Enter values for both numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        double a, b;
        try {
            a = Double.parseDouble(aStr.replaceAll("[^0-9.\\-]", ""));
            b = Double.parseDouble(bStr.replaceAll("[^0-9.\\-]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers for A and B.", Toast.LENGTH_SHORT).show();
            return;
        }

        double absDiff = Math.abs(a - b);
        DecimalFormat df = new DecimalFormat("#.######");

        resultText = "Absolute difference = " + df.format(absDiff);

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("AbsoluteDiffX Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextA.setText("");
        editTextB.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}