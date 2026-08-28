package com.example.conversortemperatura;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText editTextCelsius;
    private Button buttonConverter;
    private TextView textViewResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextCelsius = findViewById(R.id.editTextCelsius);
        buttonConverter = findViewById(R.id.buttonConverter);
        textViewResultado = findViewById(R.id.textViewResultado);

        buttonConverter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                converterTemperatura();
            }
        });
    }

    private void converterTemperatura() {
        String celsiusTexto = editTextCelsius.getText().toString().trim();

        if (celsiusTexto.isEmpty()) {
            Toast.makeText(this, "Digite uma temperatura em Celsius.", Toast.LENGTH_SHORT).show();
            return;
        }

        double celsius = Double.parseDouble(celsiusTexto);

        // Fórmula de conversão: F = C * 9/5 + 32
        double fahrenheit = celsius * 9.0 / 5.0 + 32;

        String resultado = String.format(Locale.getDefault(),
                "%.1f °C equivalem a %.1f °F", celsius, fahrenheit);
        textViewResultado.setText(resultado);
    }
}
