package com.entra21.model;

import java.time.LocalDate;

public class Gasto {
    private int id;
    private int usuarioId;
    private String descricao;
    private double valor;
    private LocalDate data;
    private String categoria;

    public Gasto(int udi, String d, double v, LocalDate dt, String ct) {
        this.usuarioId= udi;
        this.descricao = d;
        this.valor = v;
        this.data = dt;
        this.categoria = ct;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}