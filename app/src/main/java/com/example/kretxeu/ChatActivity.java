package com.example.kretxeu;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import de.hdodenhof.circleimageview.CircleImageView;

public class ChatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        // Referências do Layout
        CircleImageView imgTopo = findViewById(R.id.imgFotoChatTopo);
        TextView tvNomeTopo = findViewById(R.id.tvNomeChatTopo);
        ImageView btnVoltar = findViewById(R.id.btnBackChat);
        ImageView btnEnviar = findViewById(R.id.btnEnviar);
        EditText etMensagem = findViewById(R.id.etMensagem);
        LinearLayout container = findViewById(R.id.containerMensagens);

        // PEGA OS DADOS ENVIADOS PELA TELA ANTERIOR
        String nome = getIntent().getStringExtra("NOME_PERFIL"); // Ajustado para bater com seu PerfilBryan
        int foto = getIntent().getIntExtra("FOTO_PERFIL", 0);

        // APLICA OS DADOS NO CABEÇALHO
        if (nome != null) {
            tvNomeTopo.setText(nome);
            imgTopo.setImageResource(foto);
        }

        // Ação de Voltar
        btnVoltar.setOnClickListener(v -> finish());

        // Ação de Enviar Mensagem
        btnEnviar.setOnClickListener(v -> {
            String texto = etMensagem.getText().toString().trim();
            if (!texto.isEmpty()) {
                // Criar o balão dinamicamente
                TextView tvBalao = new TextView(this);
                tvBalao.setText(texto);
                tvBalao.setTextColor(android.graphics.Color.BLACK);
                tvBalao.setBackgroundResource(R.drawable.bg_balao_enviado); // Seu XML de balão
                tvBalao.setPadding(32, 24, 32, 24);

                // Configurar posição (Direita)
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
                params.gravity = Gravity.END;
                params.setMargins(60, 8, 0, 8);
                tvBalao.setLayoutParams(params);

                // Adicionar na tela
                container.addView(tvBalao);
                etMensagem.setText("");

                // Rolar para a última mensagem
                ScrollView scroll = (ScrollView) container.getParent();
                scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
            }
        });
    }
}