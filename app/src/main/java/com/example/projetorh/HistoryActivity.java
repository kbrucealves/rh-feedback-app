package com.example.projetorh;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Map;

public class HistoryActivity extends AppCompatActivity {

    ImageButton btnVoltarHistorico;

    ImageView imgGrafico;
    Button btnSemana, btnMes, btnTrimestre;

    TextView txtAltoEstresse, txtMedioEstresse, txtBaixoEstresse;
    TextView txtData1, txtData2, txtData3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.history_activity);


        // VOLTAR
        btnVoltarHistorico = findViewById(R.id.btnVoltarHistorico);
        btnVoltarHistorico.setOnClickListener(v -> finish());


        // GRÁFICO
        imgGrafico = findViewById(R.id.imgGrafico);

        btnSemana = findViewById(R.id.btnSemana);
        btnMes = findViewById(R.id.btnMes);
        btnTrimestre = findViewById(R.id.btnTrimestre);

        // default (primeira imagem)
        imgGrafico.setImageResource(R.drawable.graphic1_myhistory);

        btnSemana.setOnClickListener(v -> fadeGrafico(R.drawable.graphic1_myhistory));

        btnMes.setOnClickListener(v -> fadeGrafico(R.drawable.graphic2_myhistory));

        btnTrimestre.setOnClickListener(v -> fadeGrafico(R.drawable.graphic3_myhistory));


        // TEXTOS HISTÓRICO
        txtAltoEstresse = findViewById(R.id.txtAltoEstresse);
        txtMedioEstresse = findViewById(R.id.txtMedioEstresse);
        txtBaixoEstresse = findViewById(R.id.txtBaixoEstresse);

        txtData1 = findViewById(R.id.txtData1);
        txtData2 = findViewById(R.id.txtData2);
        txtData3 = findViewById(R.id.txtData3);

        // CARREGAR DADOS
        SharedPreferences prefs = getSharedPreferences("historico", MODE_PRIVATE);
        Map<String, ?> dados = prefs.getAll();

        txtData1.setText("--/--");
        txtData2.setText("--/--");
        txtData3.setText("--/--");

        for (Map.Entry<String, ?> entry : dados.entrySet()) {

            String data = entry.getKey();
            String resultado = entry.getValue().toString();

            if (resultado.equals("Alto Estresse")) {
                txtData1.setText(data);
                txtAltoEstresse.setText(resultado);
            }

            else if (resultado.equals("Médio Estresse")) {
                txtData2.setText(data);
                txtMedioEstresse.setText(resultado);
            }

            else if (resultado.equals("Baixo Estresse")) {
                txtData3.setText(data);
                txtBaixoEstresse.setText(resultado);
            }
        }
    }

    // fade in do gráfico
    private void fadeGrafico(int drawable) {

        imgGrafico.animate()
                .alpha(0f)
                .setDuration(150)
                .withEndAction(() -> {
                    imgGrafico.setImageResource(drawable);
                    imgGrafico.animate()
                            .alpha(1f)
                            .setDuration(300)
                            .start();
                })
                .start();
    }
}