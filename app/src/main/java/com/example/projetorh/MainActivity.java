package com.example.projetorh;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnAvaliacao;
    private Button btnHistorico;
    private Button btnRelatoriosRH;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.hypotheticalmenu_activity);

        btnAvaliacao = findViewById(R.id.btnAvaliacao);
        btnHistorico = findViewById(R.id.btnHistorico);
        btnRelatoriosRH = findViewById(R.id.btnRelatoriosRH);

        // Avaliação
        btnAvaliacao.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    AssessmentActivity.class
            );
            startActivity(intent);
        });

        // Histórico
        btnHistorico.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    HistoryActivity.class
            );
            startActivity(intent);
        });

        // Relatórios RH
        btnRelatoriosRH.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    RhReportsActivity.class
            );
            startActivity(intent);
        });
    }
}