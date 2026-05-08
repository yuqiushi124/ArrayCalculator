package com.example.myapplication;

import android.content.Intent;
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

public class IntegerArraySumActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_integer_array_sum);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 添加返回按钮支持
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        // 接收从上个页面传递的参数
        Intent receivedIntent = getIntent();
        String from = receivedIntent.getStringExtra("from");
        String message = receivedIntent.getStringExtra("message");

        if (from != null) {
            Toast.makeText(this, "来自: " + from + "\n消息: " + message, Toast.LENGTH_LONG).show();
        }

        IntegerArraySumActivity thispointer = this;

        // 设置求和按钮的点击监听
        Button button = findViewById(R.id.button2);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TextView tv = findViewById(R.id.integerArrayBox);
                String s = tv.getText().toString();

                if (!s.isEmpty()) {
                    IntegerArraySumExample example = new IntegerArraySumExample(s);
                    int sum = example.getSumResult();
                    Toast.makeText(thispointer, "Sum is " + sum, Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(thispointer, "请输入数字，用逗号分隔", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 跳转到 LinearLatyoutExample（注意拼写）
        Button gotoButton = findViewById(R.id.goFind);
        gotoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(thispointer, LinearLatyoutExample.class);
                intent.putExtra("UserName", "User1");
                intent.putExtra("Score", 100);
                startActivity(intent);
            }
        });

        // 跳转到 BubbleSortActivity
        Button bubbleButton = findViewById(R.id.goBubbleButton);
        bubbleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(thispointer, BubbleSortActivity.class);
                intent.putExtra("from", "整数数组求和页面");
                startActivity(intent);
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}