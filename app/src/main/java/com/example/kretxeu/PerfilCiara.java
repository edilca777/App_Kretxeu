package com.example.kretxeu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PerfilCiara extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_ciara);

        ImageView btnMatch = findViewById(R.id.btnMatchCiara);
        ImageView btnCurtir = findViewById(R.id.btnCurtirCiara);
        ImageView btnIgnorar = findViewById(R.id.btnIgnorarCiara);

        // Ação de Match
        btnMatch.setOnClickListener(v -> {
            Toast.makeText(this, "Match com Ciara! ❤️", Toast.LENGTH_SHORT).show();

            // Inicia a nova tela de Chat
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("NOME_PERFIL", "Ciara");
            intent.putExtra("FOTO_PERFIL", R.drawable.foto_ciara); // Enviando a foto da Ciara
            startActivity(intent);
        });

        // Ação de Curtir
        btnCurtir.setOnClickListener(v -> {
            Toast.makeText(this, "Você curtiu o perfil de Ciara ⭐", Toast.LENGTH_SHORT).show();
        });

        // Ação de Ignorar (Volta para a lista)
        btnIgnorar.setOnClickListener(v -> {
            finish();
        });
    }
}