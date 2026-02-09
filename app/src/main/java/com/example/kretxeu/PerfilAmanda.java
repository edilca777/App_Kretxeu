package com.example.kretxeu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PerfilAmanda extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_amanda);

        ImageView btnMatch = findViewById(R.id.btnMatchAmanda);
        ImageView btnCurtir = findViewById(R.id.btnCurtirAmanda);
        ImageView btnIgnorar = findViewById(R.id.btnIgnorarAmanda);

        // Ação de Match
        btnMatch.setOnClickListener(v -> {
            Toast.makeText(this, "Match com Amanda! ❤️", Toast.LENGTH_SHORT).show();

            // Inicia a nova tela de Chat
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("NOME_PERFIL", "Amanda");
            intent.putExtra("FOTO_PERFIL", R.drawable.foto_amanda); // Enviando a foto da Rouse
            startActivity(intent);
        });
        // Ação de Curtir
        btnCurtir.setOnClickListener(v -> {
            Toast.makeText(this, "Você curtiu o perfil de Amanda ⭐", Toast.LENGTH_SHORT).show();
        });

        // Ação de Ignorar (Volta para a lista)
        btnIgnorar.setOnClickListener(v -> {
            finish();
        });
    }
}