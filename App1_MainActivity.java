package com.example.boasvindas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNome;
    private EditText editTextIdade;
    private Button buttonEnviar;
    private TextView textViewResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ligando as variáveis Java aos componentes do layout XML
        editTextNome = findViewById(R.id.editTextNome);
        editTextIdade = findViewById(R.id.editTextIdade);
        buttonEnviar = findViewById(R.id.buttonEnviar);
        textViewResultado = findViewById(R.id.textViewResultado);

        buttonEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                exibirBoasVindas();
            }
        });
    }

    private void exibirBoasVindas() {
        String nome = editTextNome.getText().toString().trim();
        String idadeTexto = editTextIdade.getText().toString().trim();

        // Validação simples dos campos
        if (nome.isEmpty() || idadeTexto.isEmpty()) {
            Toast.makeText(this, "Preencha o nome e a idade.", Toast.LENGTH_SHORT).show();
            return;
        }

        int idade = Integer.parseInt(idadeTexto);

        String mensagem = "Bem-vindo(a), " + nome + "! Você tem " + idade + " anos.";
        textViewResultado.setText(mensagem);
    }
}
