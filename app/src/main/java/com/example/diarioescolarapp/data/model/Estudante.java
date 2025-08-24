package com.example.diarioescolarapp.data.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Estudante {
    @SerializedName("id")
    public int id;

    @SerializedName("nome")
    public String nome;

    @SerializedName("idade")
    public int idade;

    @SerializedName("notas")
    public List<Double> notas;

    @SerializedName("presenca")
    public List<Boolean> presenca;

    public Estudante(int id, String nome, int idade, List<Double> notas, List<Boolean> presenca) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.notas = notas;
        this.presenca = presenca;
    }
}