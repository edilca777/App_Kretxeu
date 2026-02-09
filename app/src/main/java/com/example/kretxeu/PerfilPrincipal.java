package com.example.kretxeu;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.io.IOException;

public class PerfilPrincipal extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private ImageView imgFotoPerfil;
    private EditText etBio, etArroba; // Adicionado etArroba
    private Uri imagemSelecionadaUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_principal);

        imgFotoPerfil = findViewById(R.id.imgFotoPerfil);
        etBio = findViewById(R.id.etBio);
        etArroba = findViewById(R.id.etArroba); // Inicializado
        Button btnAvancar = findViewById(R.id.btnAvancarPerfil);

        imgFotoPerfil.setOnClickListener(v -> abrirGaleria());

        btnAvancar.setOnClickListener(v -> {
            Intent intent = new Intent(PerfilPrincipal.this, Infoopcionais.class);

            // 1. Enviar o @ (em vez do nome do cadastro)
            intent.putExtra("arrobaUsuario", etArroba.getText().toString());
            intent.putExtra("bioUsuario", etBio.getText().toString());

            // 2. Enviar a foto como bytes
            if (imagemSelecionadaUri != null) {
                try {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imagemSelecionadaUri);
                    java.io.ByteArrayOutputStream stream = new java.io.ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 25, stream); // Compressão para garantir envio
                    byte[] byteArray = stream.toByteArray();
                    intent.putExtra("fotoByte", byteArray);
                } catch (IOException e) { e.printStackTrace(); }
            }

            startActivity(intent);
        });
    }

    private void abrirGaleria() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        startActivityForResult(Intent.createChooser(intent, "Selecionar Foto"), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            imagemSelecionadaUri = data.getData();
            imgFotoPerfil.setImageURI(imagemSelecionadaUri);
        }
    }
}