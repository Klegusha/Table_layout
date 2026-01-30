package com.example.table_layour;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Bundle bundle = getIntent().getExtras();
        TextView tekst = findViewById(R.id.wynik);

        if(bundle != null){
            String imie = bundle.getString("odpowiedz");
            StringBuilder sb = new StringBuilder();
            sb.append("Masz na imie: ").append(imie);
            boolean ang = bundle.getBoolean("angielski");
            boolean ger = bundle.getBoolean("niemiecki");
            boolean fre = bundle.getBoolean("francuski");

            if(ang || ger || fre){
                sb.append("Wybrane języki: ");
                if(ang) sb.append("Angielski, ");
                if(ger) sb.append("Niemiecki, ");
                if(fre) sb.append("Francuski, ");
            }
            tekst.setText(sb.toString());
        }
    }
}