package com.joao.locacao_equipamentos.repository;

import com.joao.locacao_equipamentos.entidades.Locacao;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class LocacaoRepository {
    private Map<Long, Locacao> banco = new HashMap<>();
    private Long contador = 1L;

    public Locacao salvar(Locacao locacao) {
        locacao.setId(contador);
        banco.put(contador, locacao);
        contador++;
        return locacao;
    }

    public List<Locacao> listar() {
        List<Locacao> lista = new ArrayList<>();
        for (Locacao locacao : banco.values()) {
            if (!locacao.isDeleted()) {
                lista.add(locacao);
            }
        }
        return lista;
    }

    public Optional<Locacao> buscarPorId(Long id) {
        Locacao locacao = banco.get(id);
        if (locacao == null || locacao.isDeleted()) return Optional.empty();
        return Optional.of(locacao);
    }

    public Locacao atualizar(Long id, Locacao locacaoAtualizada) {
        Locacao locacao = banco.get(id);

        if (locacao != null && !locacao.isDeleted()) {
            locacaoAtualizada.setId(id);
            banco.put(id, locacaoAtualizada);
            return locacaoAtualizada;
        }
        return null;
    }
    public void deletar(Long id) {
        Locacao locacao = banco.get(id);
        if (locacao != null) locacao.setDeleted(true);
    }
}