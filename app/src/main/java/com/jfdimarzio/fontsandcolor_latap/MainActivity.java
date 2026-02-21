package com.jfdimarzio.fontsandcolor_latap;

import android.graphics.Color;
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

    private int colorIndex = 0;
    private float fontSize = 30f;
    private final int[] colors = {
            Color.RED, Color.GREEN, Color.BLUE,
            Color.CYAN, Color.YELLOW, Color.MAGENTA
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Edge-to-edge padding fix
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // UI components
        TextView textView = findViewById(R.id.textView);
        Button fontButton = findViewById(R.id.button1);
        Button colorButton = findViewById(R.id.button2);

        // Change font size
        fontButton.setOnClickListener(v -> {
            textView.setTextSize(fontSize);
            fontSize += 5;
            if (fontSize >= 50) fontSize = 30;
        });

        // Change text color
        colorButton.setOnClickListener(v -> {
            textView.setTextColor(colors[colorIndex]);
            colorIndex = (colorIndex + 1) % colors.length;
        });
    }
}