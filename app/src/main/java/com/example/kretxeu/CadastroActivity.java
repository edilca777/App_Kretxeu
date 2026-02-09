package com.example.kretxeu;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class CadastroActivity extends AppCompatActivity {

    private EditText etNome, etNascimento, etGenero, etEmail, etSenha;
    private Button btnContinuar, btnVerTermos;
    private ImageView btnCalendario; // Ícone do calendário
    private boolean termosAceitos = false;
    private boolean eMaiorDeIdade = false; // Nova validação

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        // Inicialização
        etNome = findViewById(R.id.etNome);
        etNascimento = findViewById(R.id.etNascimento);
        etGenero = findViewById(R.id.etGenero);
        etEmail = findViewById(R.id.etEmail);
        etSenha = findViewById(R.id.etSenha);
        btnVerTermos = findViewById(R.id.btnVerTermos);
        btnContinuar = findViewById(R.id.btnContinuar);
        btnCalendario = findViewById(R.id.btnCalendario); // Referência do ícone

        btnContinuar.setEnabled(false);
        etNascimento.setFocusable(false); // Impede digitar manualmente

        // --- LÓGICA DO CALENDÁRIO ---
        btnCalendario.setOnClickListener(v -> abrirCalendario());
        etNascimento.setOnClickListener(v -> abrirCalendario()); // Abre ao clicar no campo também

        btnVerTermos.setOnClickListener(v -> {
            termosAceitos = true;
            validarFormulario();
            Intent intent = new Intent(CadastroActivity.this, TermosActivity.class);
            startActivity(intent);
        });

        TextWatcher validador = new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { validarFormulario(); }
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void afterTextChanged(Editable s) {}
        };

        etNome.addTextChangedListener(validador);
        etEmail.addTextChangedListener(validador);
        etSenha.addTextChangedListener(validador);
        etNascimento.addTextChangedListener(validador);
        etGenero.addTextChangedListener(validador);

        btnContinuar.setOnClickListener(v -> {
            Intent intent = new Intent(CadastroActivity.this, PerfilPrincipal.class);
            intent.putExtra("nomeUsuario", etNome.getText().toString());
            startActivity(intent);
        });
    }

    private void abrirCalendario() {
        final Calendar c = Calendar.getInstance();
        int anoAtual = c.get(Calendar.YEAR);
        int mesAtual = c.get(Calendar.MONTH);
        int diaAtual = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePicker = new DatePickerDialog(this, (view, ano, mes, dia) -> {
            String dataFormatada = dia + "/" + (mes + 1) + "/" + ano;
            etNascimento.setText(dataFormatada);

            // Validação de Idade (18 anos)
            verificarIdade(ano, mes, dia);
        }, anoAtual, mesAtual, diaAtual);

        datePicker.show();
    }

    private void verificarIdade(int ano, int mes, int dia) {
        Calendar hoje = Calendar.getInstance();
        int idade = hoje.get(Calendar.YEAR) - ano;

        if (hoje.get(Calendar.MONTH) < mes ||
                (hoje.get(Calendar.MONTH) == mes && hoje.get(Calendar.DAY_OF_MONTH) < dia)) {
            idade--;
        }

        if (idade >= 18) {
            eMaiorDeIdade = true;
        } else {
            eMaiorDeIdade = false;
            etNascimento.setError("Proibido para menores de 18 anos");
            Toast.makeText(this, "Desculpe, você precisa ter 18 anos ou mais.", Toast.LENGTH_LONG).show();
        }
        validarFormulario();
    }

    private void validarFormulario() {
        String email = etEmail.getText().toString().trim();
        boolean emailValido = email.contains("@") && email.contains(".");

        boolean camposPreenchidos = !etNome.getText().toString().trim().isEmpty() &&
                !etSenha.getText().toString().isEmpty() &&
                !etNascimento.getText().toString().isEmpty();

        // Só ativa se for maior de idade E aceitou termos E preencheu tudo
        btnContinuar.setEnabled(emailValido && camposPreenchidos && termosAceitos && eMaiorDeIdade);
    }
}