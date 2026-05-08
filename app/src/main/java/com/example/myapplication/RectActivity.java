package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RectActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rect);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RectActivity thispointer = this;
        Button button = findViewById(R.id.resultButton);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TextView view1 = findViewById(R.id.widthBox);
                TextView view2 = findViewById(R.id.heightBox);

                double width = Double.parseDouble(view1.getText().toString());
                double height = Double.parseDouble(view2.getText().toString());
                RectExample rectExample = new RectExample(width, height);

                String result = "Area = " + rectExample.getArea() + ", Length = " + rectExample.getLength();
                Toast.makeText(thispointer, result, Toast.LENGTH_LONG).show();
            }
        });
    }
}