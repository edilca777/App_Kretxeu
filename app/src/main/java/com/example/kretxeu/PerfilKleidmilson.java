package com.example.kretxeu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PerfilKleidmilson extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_kleidmilson);

        ImageView btnMatch = findViewById(R.id.btnMatchKleidmilson);
        ImageView btnCurtir = findViewById(R.id.btnCurtirKleidmilson);
        ImageView btnIgnorar = findViewById(R.id.btnIgnorarKleidmilson);

        // Ação de Match
        btnMatch.setOnClickListener(v -> {
            Toast.makeText(this, "Match com Kleidmilson! ❤️", Toast.LENGTH_SHORT).show();

            // Inicia a nova tela de Chat
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("NOME_PERFIL", "Kleidmilson");
            intent.putExtra("FOTO_PERFIL", R.drawable.foto_kleidmilson); // Enviando a foto da Rouse
            startActivity(intent);
        });
        // Ação de Curtir
        btnCurtir.setOnClickListener(v -> {
            Toast.makeText(this, "Você curtiu o perfil de Kleidmilson ⭐", Toast.LENGTH_SHORT).show();
        });

        // Ação de Ignorar (Volta para a lista)
        btnIgnorar.setOnClickListener(v -> {
            finish();
        });
    }
}