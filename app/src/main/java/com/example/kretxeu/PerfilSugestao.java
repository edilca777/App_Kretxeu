package com.example.kretxeu;

public class PerfilSugestao {

    private String nome;
    private int foto;

    public PerfilSugestao(String nome, int foto) {
        this.nome = nome;
        this.foto = foto;
    }

    public String getNome() {
        return nome;
    }

    public int getFoto() {
        return foto;
    }
}
