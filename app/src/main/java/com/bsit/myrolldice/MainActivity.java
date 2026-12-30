package com.bsit.myrolldice;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.IdRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rgDiceCount;
    private Button btnRoll;
    private TextView tvMainResult;
    private LinearLayout containerResults;

    // Current selected dice count (default 1)
    private int diceCount = 1;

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

        // Bind views
        rgDiceCount = findViewById(R.id.rgDiceCount);
        btnRoll = findViewById(R.id.btnRoll);
        tvMainResult = findViewById(R.id.tvMainResult);
        containerResults = findViewById(R.id.containerResults);

        // RadioGroup listener
        rgDiceCount.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rb1) diceCount = 1;
            else if (checkedId == R.id.rb2) diceCount = 2;
            else if (checkedId == R.id.rb3) diceCount = 3;
            else if (checkedId == R.id.rb4) diceCount = 4;

            Toast.makeText(this, diceCount + " dice selected", Toast.LENGTH_SHORT).show();
        });

        // Roll button listener
        btnRoll.setOnClickListener(v -> rollDice());
    }

    // Roll dice and display results
    private void rollDice() {
        containerResults.removeAllViews(); // clear previous
        StringBuilder summary = new StringBuilder();

        for (int i = 1; i <= diceCount; i++) {
            double randNo = Math.random() * 6 + 1;
            int randD = (int) Math.round(randNo);

            // Avoid value > 6
            if (randD > 6) randD = 6;

            summary.append("Dice-").append(i).append(" (").append(randD).append(")\n");

            // Add TextView for each dice
            TextView tv = new TextView(this);
            tv.setText("Dice-" + i + " (" + randD + ")");
            tv.setTextSize(18);
            containerResults.addView(tv);
        }

        tvMainResult.setText("Results:\n" + summary.toString());
    }

}
