package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class LinearLatyoutExample extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_linear_latyout_example);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);

        //
        Button button = findViewById(R.id.button3);
        EditText array1Box = findViewById(R.id.array1Box);
        EditText array2Box = findViewById(R.id.array2Box);
        EditText resultBox = findViewById(R.id.sameItemsResultBox);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String array1 = array1Box.getText().toString();
                String array2 = array2Box.getText().toString();

                SameItemsInArrayExample sameItemsInArrayExample = new SameItemsInArrayExample( array1, array2);
                ArrayList<Integer> arrayList =sameItemsInArrayExample.findSameItems();

//                String result = "";
//                for(int i: arrayList){
//                    result += String.valueOf(i);
//                    result += ",";
//                }
                String result=TextUtils.join(",",arrayList);

                resultBox.setText( result );
            }
        });

      Intent intent = getIntent();
      String userName = intent.getStringExtra("UserName");
      int score = intent.getIntExtra("Score",-1);

        Toast.makeText(this, "UserName: " + userName + "; Score: " + score, Toast.LENGTH_LONG)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp(){
        finish();
        return true;
    }
}