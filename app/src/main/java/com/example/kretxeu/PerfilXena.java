package com.example.kretxeu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PerfilXena extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_xena);

        ImageView btnMatch = findViewById(R.id.btnMatchXena);
        ImageView btnCurtir = findViewById(R.id.btnCurtirXena);
        ImageView btnIgnorar = findViewById(R.id.btnIgnorarXena);

        // Ação de Match
        btnMatch.setOnClickListener(v -> {
            Toast.makeText(this, "Match com Xena! ❤️", Toast.LENGTH_SHORT).show();

            // Inicia a nova tela de Chat
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("NOME_PERFIL", "Xena");
            intent.putExtra("FOTO_PERFIL", R.drawable.foto_xena); // Enviando a foto do Xena
            startActivity(intent);
        });

        // Ação de Curtir
        btnCurtir.setOnClickListener(v -> {
            Toast.makeText(this, "Você curtiu o perfil de Xena ⭐", Toast.LENGTH_SHORT).show();
        });

        // Ação de Ignorar (Volta para a lista)
        btnIgnorar.setOnClickListener(v -> {
            finish();
        });
    }
}