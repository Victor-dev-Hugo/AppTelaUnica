package com.example.leideohm;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTensao;    // V
    private EditText editTextResistencia; // R
    private EditText editTextCorrente;    // I
    private Button buttonCalcular;
    private TextView textViewResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTensao = findViewById(R.id.editTextTensao);
        editTextResistencia = findViewById(R.id.editTextResistencia);
        editTextCorrente = findViewById(R.id.editTextCorrente);
        buttonCalcular = findViewById(R.id.buttonCalcular);
        textViewResultado = findViewById(R.id.textViewResultado);

        buttonCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular();
            }
        });
    }

    private void calcular() {
        String vTexto = editTextTensao.getText().toString().trim();
        String rTexto = editTextResistencia.getText().toString().trim();
        String iTexto = editTextCorrente.getText().toString().trim();

        boolean temV = !vTexto.isEmpty();
        boolean temR = !rTexto.isEmpty();
        boolean temI = !iTexto.isEmpty();

        int quantidadePreenchidos = (temV ? 1 : 0) + (temR ? 1 : 0) + (temI ? 1 : 0);

        // A Primeira Lei de Ohm exige exatamente dois valores conhecidos
        // para calcular o terceiro: V = R * I
        if (quantidadePreenchidos != 2) {
            Toast.makeText(this,
                    "Preencha exatamente dois campos e deixe o terceiro em branco.",
                    Toast.LENGTH_LONG).show();
            return;
        }

        try {
            if (temV && temR) {
                // Falta a Corrente (I) -> I = V / R
                double v = Double.parseDouble(vTexto);
                double r = Double.parseDouble(rTexto);
                if (r == 0) {
                    textViewResultado.setText("Resistência não pode ser zero.");
                    return;
                }
                double i = v / r;
                textViewResultado.setText(String.format(Locale.getDefault(),
                        "Corrente (I) = %.2f A", i));

            } else if (temV && temI) {
                // Falta a Resistência (R) -> R = V / I
                double v = Double.parseDouble(vTexto);
                double i = Double.parseDouble(iTexto);
                if (i == 0) {
                    textViewResultado.setText("Corrente não pode ser zero.");
                    return;
                }
                double r = v / i;
                textViewResultado.setText(String.format(Locale.getDefault(),
                        "Resistência (R) = %.2f Ω", r));

            } else if (temR && temI) {
                // Falta a Tensão (V) -> V = R * I
                double r = Double.parseDouble(rTexto);
                double i = Double.parseDouble(iTexto);
                double v = r * i;
                textViewResultado.setText(String.format(Locale.getDefault(),
                        "Tensão (V) = %.2f V", v));
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Digite apenas valores numéricos válidos.", Toast.LENGTH_SHORT).show();
        }
    }
}
