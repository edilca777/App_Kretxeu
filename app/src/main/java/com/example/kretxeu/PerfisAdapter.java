package com.example.kretxeu;  // Ajusta para o teu package real

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PerfisAdapter extends RecyclerView.Adapter<PerfisAdapter.ViewHolder> {

    private final List<PerfilSugestao> perfis;

    public PerfisAdapter(List<PerfilSugestao> perfis) {
        this.perfis = perfis;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.perfil_sugestao, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PerfilSugestao perfil = perfis.get(position);

        holder.tvNome.setText(perfil.getNome());
        holder.imgFoto.setImageResource(perfil.getFoto());

        // Ação do botão "Ignorar"
        holder.btnIgnorar.setOnClickListener(v -> {
            Toast.makeText(v.getContext(), "Ignorou " + perfil.getNome(), Toast.LENGTH_SHORT).show();
            // Aqui podes remover o item da lista se quiseres
            // perfis.remove(position);
            // notifyItemRemoved(position);
        });

        // Ação do botão "Curtir"
        holder.btnCurtir.setOnClickListener(v -> {
            Toast.makeText(v.getContext(), "Curtiu " + perfil.getNome() + " ❤️", Toast.LENGTH_SHORT).show();
            // Aqui podes implementar lógica de match ou like
        });
    }

    @Override
    public int getItemCount() {
        return perfis.size();
    }

    // Classe interna ViewHolder
    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgFoto;
        TextView tvNome;
        Button btnIgnorar;
        Button btnCurtir;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgFoto = itemView.findViewById(R.id.imgFotoPerfil); // ✅ ID CERTO
            tvNome = itemView.findViewById(R.id.tvNome);
            btnIgnorar = itemView.findViewById(R.id.btnIgnorar);
            btnCurtir = itemView.findViewById(R.id.btnCurtir);
        }
    }
}