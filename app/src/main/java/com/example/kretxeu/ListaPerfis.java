package com.example.kretxeu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class ListaPerfis extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.item_perfil);

        // Configuração dos cliques usando os IDs dos Layouts (os quadrados)

        // 1. Rouse
        configurarClique(R.id.layoutRouse, PerfilRouse.class);

        // 2. Bryan
        configurarClique(R.id.layoutBryan, PerfilBryan.class);

        // 3. Ciara
        configurarClique(R.id.layoutCiara, PerfilCiara.class);

        // 4. Lia
        configurarClique(R.id.layoutLia, PerfilLia.class);

        // 5. Xena
        configurarClique(R.id.layoutXena, PerfilXena.class);

        //6. Liz
        configurarClique(R.id.layoutLiz, PerfilLiz.class);

        //6. Luíza
        configurarClique(R.id.layoutLuíza, PerfilLuiza.class);

        //6. Kleidmilson
        configurarClique(R.id.layoutKleidmilson, PerfilKleidmilson.class);

        //6. Ingrid
        configurarClique(R.id.layoutIngrid, PerfilIngrid.class);

        //6. Marcelo
        configurarClique(R.id.layoutMarcelo, PerfilMarcelo.class);

        //6. Amanda
        configurarClique(R.id.layoutAmanda, PerfilAmanda.class);

        //6. Lucas
        configurarClique(R.id.layoutLLucas, PerfilLucas.class);
    }

    /**
     * Método auxiliar para configurar o clique em um layout e abrir uma Activity
     * Isso reduz a repetição de código e facilita a manutenção.
     */
    private void configurarClique(int idLayout, Class<?> activityDestino) {
        View layout = findViewById(idLayout);
        if (layout != null) {
            layout.setOnClickListener(v -> {
                Intent intent = new Intent(this, activityDestino);
                startActivity(intent);
            });
        }
    }
}