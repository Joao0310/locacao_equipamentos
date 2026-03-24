package com.joao.locacao_equipamentos.repository;

import com.joao.locacao_equipamentos.entidades.Equipamento;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class EquipamentoRepository {
    private Map<Long, Equipamento> banco = new HashMap<>();
    private Long contador = 1L;

    public Equipamento salvar(Equipamento equipamento) {
        equipamento.setId(contador);
        banco.put(contador, equipamento);
        contador++;
        return equipamento;
    }

    public List<Equipamento> listar() {
        List<Equipamento> lista = new ArrayList<>();
        for (Equipamento equipamento : banco.values()) {
            if (!equipamento.isDeleted()) {
                lista.add(equipamento);
            }
        }
        return lista;
    }

    public Optional<Equipamento> buscarPorId(Long id) {
        Equipamento equipamento = banco.get(id);
        if (equipamento == null || equipamento.isDeleted()) {
            return Optional.empty();
        }
        return Optional.of(equipamento);
    }

    public void deletar(Long id) {
        Equipamento equipamento = banco.get(id);
        if (equipamento != null) {
            equipamento.setDeleted(true);
        }
    }

    public Equipamento atualizar(Long id, Equipamento equipamentoAtualizado) {
        Equipamento equipamento = banco.get(id);

        if (equipamento != null && !equipamento.isDeleted()) {
            equipamentoAtualizado.setId(id);
            banco.put(id, equipamentoAtualizado);
            return equipamentoAtualizado;
        }
        return null;
    }
}