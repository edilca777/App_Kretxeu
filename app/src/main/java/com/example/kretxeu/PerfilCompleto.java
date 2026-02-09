package com.example.kretxeu;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PerfilCompleto extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_completo);

        // 1. Vincular os componentes do seu XML
        ImageView imgFoto = findViewById(R.id.imgFotoPerfil);
        TextView tvNome = findViewById(R.id.tvDisplayName);
        TextView tvBio = findViewById(R.id.tvBio);
        Button btnContinuar = findViewById(R.id.btnContinuar);
        // Supondo que o ID do seu botão de editar seja btnEditarPerfil
        Button btnEditarPerfil = findViewById(R.id.btnEditarPerfil);

        // 2. Receber os dados enviados das telas anteriores
        String arroba = getIntent().getStringExtra("arrobaUsuario");
        String bioOpcional = getIntent().getStringExtra("bioUsuario");
        byte[] byteArray = getIntent().getByteArrayExtra("fotoByte");

        // 3. Preencher a tela com os dados

        // Exibir o @ (Nome de utilizador)
        if (arroba != null && !arroba.isEmpty()) {
            if (!arroba.startsWith("@")) arroba = "@" + arroba;
            tvNome.setText(arroba);
        }

        // Exibir a Bio
        if (bioOpcional != null && !bioOpcional.isEmpty()) {
            tvBio.setText(bioOpcional);
        } else {
            tvBio.setText("Olá! Estou a usar o Kretxeu ❤️");
        }

        // Reconstruir a Foto
        if (byteArray != null) {
            Bitmap bitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
            imgFoto.setImageBitmap(bitmap);
            imgFoto.setClipToOutline(true);
        }

        // 4. Ações dos Botões

        // Botão Editar: Volta para a PerfilPrincipal
        if (btnEditarPerfil != null) {
            btnEditarPerfil.setOnClickListener(v -> {
                Intent intent = new Intent(PerfilCompleto.this, PerfilPrincipal.class);
                startActivity(intent);
            });
        }

        // Botão Continuar: Vai para a Lista de Perfis
        btnContinuar.setOnClickListener(v -> {
            Intent intent = new Intent(PerfilCompleto.this, ListaPerfis.class);
            startActivity(intent);
        });
    }
}