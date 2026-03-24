package com.joao.locacao_equipamentos.entidades;

import java.time.LocalDate;

public class Locacao {
    private Long id;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private com.joao.locacao_equipamentos.entidades.Cliente cliente;
    private com.joao.locacao_equipamentos.entidades.Equipamento equipamento;
    private boolean deleted;

    public Locacao(LocalDate dataInicio, LocalDate dataFim, com.joao.locacao_equipamentos.entidades.Cliente cliente, com.joao.locacao_equipamentos.entidades.Equipamento equipamento) {
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.cliente = cliente;
        this.equipamento = equipamento;
        this.deleted = false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public com.joao.locacao_equipamentos.entidades.Cliente getCliente() {
        return cliente;
    }

    public void setCliente(com.joao.locacao_equipamentos.entidades.Cliente cliente) {
        this.cliente = cliente;
    }

    public com.joao.locacao_equipamentos.entidades.Equipamento getEquipamento() {
        return equipamento;
    }

    public void setEquipamento(com.joao.locacao_equipamentos.entidades.Equipamento equipamento) {
        this.equipamento = equipamento;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}
