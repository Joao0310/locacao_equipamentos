package com.joao.locacao_equipamentos.service;

import com.joao.locacao_equipamentos.entidades.Equipamento;
import com.joao.locacao_equipamentos.entidades.Locacao;
import com.joao.locacao_equipamentos.repository.EquipamentoRepository;
import com.joao.locacao_equipamentos.repository.LocacaoRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class LocacaoService {
    private LocacaoRepository repository;
    private EquipamentoRepository equipamentoRepository;

    public LocacaoService(LocacaoRepository repository, EquipamentoRepository equipamentoRepository) {
        this.repository = repository;
        this.equipamentoRepository = equipamentoRepository;
    }

    public Locacao salvar(Locacao locacao) {
        List<Equipamento> equipamentos = equipamentoRepository.listar();
        if (equipamentos.isEmpty()) {
            return null;
        }
        locacao.setEquipamento(equipamentos.get(0));
        return repository.salvar(locacao);
    }

    public List <Locacao> listar() {
        return repository.listar();
    }

    public Locacao buscarPorId(Long id) {
        return repository.buscarPorId(id).orElseThrow(() -> new RuntimeException("Locação não encontrada"));
    }

    public Locacao atualizar(Long id, Locacao locacao) {
        return repository.atualizar(id, locacao);
    }

    public void deletar(Long id) {
        repository.deletar(id);
    }
}