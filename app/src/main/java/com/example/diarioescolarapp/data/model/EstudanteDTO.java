package com.example.diarioescolarapp.data.model;

import com.google.gson.annotations.SerializedName;

public class EstudanteDTO {
    @SerializedName("id")
    public int id;

    @SerializedName("nome")
    public String nome;

    @SerializedName("idade")
    public int idade;

    public EstudanteDTO(int id, String nome, int idade) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
    }
}