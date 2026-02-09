package com.example.kretxeu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Infoopcionais extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_opcionais);

        Button btnFinalizar = findViewById(R.id.btnFinalizarCadastro);

        btnFinalizar.setOnClickListener(v -> {
            Intent intent = new Intent(Infoopcionais.this, PerfilCompleto.class);

            // REPASSANDO O @, BIO E FOTO
            intent.putExtra("arrobaUsuario", getIntent().getStringExtra("arrobaUsuario"));
            intent.putExtra("bioUsuario", getIntent().getStringExtra("bioUsuario"));
            intent.putExtra("fotoByte", getIntent().getByteArrayExtra("fotoByte"));

            startActivity(intent);
            finish();
        });
    }
}