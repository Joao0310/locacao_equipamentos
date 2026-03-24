package com.joao.locacao_equipamentos.repository;

import com.joao.locacao_equipamentos.entidades.Cliente;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ClienteRepository {
    private Map<Long, Cliente> banco = new HashMap<>();
    private Long contador = 1L;

    public Cliente salvar(Cliente cliente) {
        cliente.setId(contador);
        banco.put(contador, cliente);
        contador++;
        return cliente;
    }

    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        for (Cliente c : banco.values()) {
            if (!c.isDeleted()) {
                lista.add(c);
            }
        }
        return lista;
    }

    public Optional<Cliente> buscarPorId(Long id) {
        Cliente cliente = banco.get(id);
        if (cliente == null || cliente.isDeleted()) {
            return Optional.empty();
        }
        return Optional.of(cliente);
    }

    public void deletar(Long id) {
        Cliente cliente = banco.get(id);
        if (cliente != null) {
            cliente.setDeleted(true);
        }
    }

    public Cliente atualizar(Long id, Cliente clienteAtualizado) {
        Cliente cliente = banco.get(id);
        if (cliente != null && !cliente.isDeleted()) {
            clienteAtualizado.setId(id);
            banco.put(id, clienteAtualizado);
            return clienteAtualizado;
        }
        return null;
    }
}
