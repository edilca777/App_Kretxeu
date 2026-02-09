package com.example.kretxeu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PerfilLia extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_lia);

        ImageView btnMatch = findViewById(R.id.btnMatchLia);
        ImageView btnCurtir = findViewById(R.id.btnCurtirLia);
        ImageView btnIgnorar = findViewById(R.id.btnIgnorarLia);

        // Ação de Match
        btnMatch.setOnClickListener(v -> {
            Toast.makeText(this, "Match com Lia! ❤️", Toast.LENGTH_SHORT).show();

            // Inicia a nova tela de Chat
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("NOME_PERFIL", "Lia");
            intent.putExtra("FOTO_PERFIL", R.drawable.foto_lia); // Enviando a foto da Lia
            startActivity(intent);
        });

        // Ação de Curtir
        btnCurtir.setOnClickListener(v -> {
            Toast.makeText(this, "Você curtiu o perfil de Lia ⭐", Toast.LENGTH_SHORT).show();
        });

        // Ação de Ignorar (Volta para a lista)
        btnIgnorar.setOnClickListener(v -> {
            finish();
        });
    }
}