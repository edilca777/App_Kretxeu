package com.example.kretxeu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PerfilBryan extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_bryan);

        ImageView btnMatch = findViewById(R.id.btnMatchBryan);
        ImageView btnCurtir = findViewById(R.id.btnCurtirBryan);
        ImageView btnIgnorar = findViewById(R.id.btnIgnorarBryan);

        // Ação de Match
        btnMatch.setOnClickListener(v -> {
            Toast.makeText(this, "Match com Bryan! ❤️", Toast.LENGTH_SHORT).show();

            // Inicia a nova tela de Chat
            // Dentro do clique do botão de Match no perfil do Bryan
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("NOME_PERFIL", "Bryan");
            intent.putExtra("FOTO_PERFIL", R.drawable.foto_bryan); // Enviando a foto do Bryan
            startActivity(intent);
        });
        // Ação de Curtir
        btnCurtir.setOnClickListener(v -> {
            Toast.makeText(this, "Você curtiu o perfil de Bryan ⭐", Toast.LENGTH_SHORT).show();
        });

        // Ação de Ignorar (Volta para a lista)
        btnIgnorar.setOnClickListener(v -> {
            finish();
        });
    }
}