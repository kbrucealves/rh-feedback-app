package com.example.projetorh;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.widget.ImageButton;

public class RhReportsActivity extends AppCompatActivity {

    ImageButton btnVoltarRH;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.reports_activity);

        btnVoltarRH = findViewById(R.id.btnVoltarRH);

        btnVoltarRH.setOnClickListener(v -> {
            Intent intent = new Intent(RhReportsActivity.this, MainActivity.class);
            startActivity(intent);
            finish(); // fecha a tela atual
        });
    }
}
