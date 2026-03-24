package com.joao.locacao_equipamentos.service;

import com.joao.locacao_equipamentos.entidades.Equipamento;
import com.joao.locacao_equipamentos.repository.EquipamentoRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EquipamentoService {
    private EquipamentoRepository repository;

    public EquipamentoService(EquipamentoRepository repository) {
        this.repository = repository;
    }

    public Equipamento salvar(Equipamento equipamento) {
        if (equipamento.getNome() == null || equipamento.getCategoria() == null ||
                equipamento.getCodigoPatrimonio() == null) {
            throw new RuntimeException("Todos os campos são obrigatórios");
        }
        return repository.salvar(equipamento);
    }

    public List<Equipamento> listar() {
        return repository.listar();
    }

    public Equipamento buscarPorId(Long id) {
        return repository.buscarPorId(id).orElseThrow(() -> new RuntimeException("Equipamento não encontrado"));
    }

    public Equipamento atualizar(Long id, Equipamento equipamento) {
        if (equipamento.getNome() == null || equipamento.getCategoria() == null ||
                equipamento.getCodigoPatrimonio() == null) {
            throw new RuntimeException("Todos os campos são obrigatórios");
        }

        return repository.atualizar(id, equipamento);
    }

    public void deletar(Long id) {
        repository.deletar(id);
    }
}