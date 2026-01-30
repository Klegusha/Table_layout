package com.example.table_layour;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
    }

    public void resetuj(View view){
        CheckBox ang = findViewById(R.id.angielski);
        CheckBox ger = findViewById(R.id.niemiecki);
        CheckBox fre = findViewById(R.id.francuski);
        ang.setChecked(false);
        ger.setChecked(false);
        fre.setChecked(false);

        EditText txt = findViewById(R.id.odpowiedz);
        txt.setText("");
    }

    public void wyslij(View view){
        CheckBox ang = findViewById(R.id.angielski);
        CheckBox ger = findViewById(R.id.niemiecki);
        CheckBox fre = findViewById(R.id.francuski);
        EditText txt = findViewById(R.id.odpowiedz);
        Intent przesylanie = new Intent(this, MainActivity2.class);
        przesylanie.putExtra("angielski", ang.isChecked());
        przesylanie.putExtra("niemiecki", ger.isChecked());
        przesylanie.putExtra("francuski", fre.isChecked());
        przesylanie.putExtra("odpowiedz", txt.getText().toString());
        startActivity(przesylanie);
    }
}