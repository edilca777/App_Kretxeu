package com.example.kretxeu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PerfilMarcelo extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_marcelo);

        ImageView btnMatch = findViewById(R.id.btnMatchMarcelo);
        ImageView btnCurtir = findViewById(R.id.btnCurtirMarcelo);
        ImageView btnIgnorar = findViewById(R.id.btnIgnorarMarcelo);

        // Ação de Match
        btnMatch.setOnClickListener(v -> {
            Toast.makeText(this, "Match com Marcelo! ❤️", Toast.LENGTH_SHORT).show();

            // Inicia a nova tela de Chat
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("NOME_PERFIL", "Marcelo");
            intent.putExtra("FOTO_PERFIL", R.drawable.foto_marcelo); // Enviando a foto da Rouse
            startActivity(intent);
        });
        // Ação de Curtir
        btnCurtir.setOnClickListener(v -> {
            Toast.makeText(this, "Você curtiu o perfil de Marcelo⭐", Toast.LENGTH_SHORT).show();
        });

        // Ação de Ignorar (Volta para a lista)
        btnIgnorar.setOnClickListener(v -> {
            finish();
        });
    }
}