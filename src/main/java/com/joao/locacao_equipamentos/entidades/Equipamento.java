package com.joao.locacao_equipamentos.entidades;

public class Equipamento {
    private Long id;
    private String nome;
    private String categoria;
    private double valorDiaria;
    private String codigoPatrimonio;
    private boolean deleted;

    public Equipamento(String nome, String categoria, double valorDiaria, String codigoPatrimonio) {
        this.nome = nome;
        this.categoria = categoria;
        this.valorDiaria = valorDiaria;
        this.codigoPatrimonio = codigoPatrimonio;
        this.deleted = false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public void setCodigoPatrimonio(String codigoPatrimonio) {
        this.codigoPatrimonio = codigoPatrimonio;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}
