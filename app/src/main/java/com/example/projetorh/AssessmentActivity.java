package com.example.projetorh;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AssessmentActivity extends AppCompatActivity {

    ImageButton btnVoltarAvaliacao;
    Button btnFinalizar;

    RadioGroup rg1, rg2, rg3, rg4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.assessment_activity);

        // BOTÕES
        btnVoltarAvaliacao = findViewById(R.id.btnVoltarAvaliacao);
        btnFinalizar = findViewById(R.id.btnFinalizar);

        // RADIO GROUPS
        rg1 = findViewById(R.id.rgPergunta1);
        rg2 = findViewById(R.id.rgPergunta2);
        rg3 = findViewById(R.id.rgPergunta3);
        rg4 = findViewById(R.id.rgPergunta4);

        // VOLTAR
        btnVoltarAvaliacao.setOnClickListener(v -> finish());

        // FINALIZAR
        btnFinalizar.setOnClickListener(v -> {

            if (rg1.getCheckedRadioButtonId() == -1 ||
                    rg2.getCheckedRadioButtonId() == -1 ||
                    rg3.getCheckedRadioButtonId() == -1 ||
                    rg4.getCheckedRadioButtonId() == -1) {

                Toast.makeText(this,
                        "Responda todas as perguntas.",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // SCORE
            int score = 0;

            score += getValor(rg1.getCheckedRadioButtonId());
            score += getValor(rg2.getCheckedRadioButtonId());
            score += getValor(rg3.getCheckedRadioButtonId());
            score += getValor(rg4.getCheckedRadioButtonId());

            // RESULTADO
            String resultado;

            if (score <= 6) {
                resultado = "Baixo Estresse";
            } else if (score <= 10) {
                resultado = "Médio Estresse";
            } else {
                resultado = "Alto Estresse";
            }

            // DATA
            String data = new SimpleDateFormat(
                    "dd/MM",
                    Locale.getDefault()
            ).format(new Date());

            // SALVAR
            SharedPreferences prefs =
                    getSharedPreferences("historico", MODE_PRIVATE);

            SharedPreferences.Editor editor = prefs.edit();
            editor.putString(data, resultado);
            editor.apply();

            Toast.makeText(this,
                    "Avaliação salva!",
                    Toast.LENGTH_SHORT).show();

            // IR PARA HISTÓRICO
            startActivity(new Intent(
                    AssessmentActivity.this,
                    HistoryActivity.class
            ));

            finish();
        });
    }

    // função de pontos
    private int getValor(int id) {

        if (id == R.id.p1_op1 || id == R.id.p2_op1 || id == R.id.p3_op1 || id == R.id.p4_op1) {
            return 1;
        }

        if (id == R.id.p1_op2 || id == R.id.p2_op2 || id == R.id.p3_op2 || id == R.id.p4_op2) {
            return 2;
        }

        if (id == R.id.p1_op3 || id == R.id.p2_op3 || id == R.id.p3_op3 || id == R.id.p4_op3) {
            return 3;
        }

        return 4;
    }
}