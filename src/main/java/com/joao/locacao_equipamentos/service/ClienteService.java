package com.joao.locacao_equipamentos.service;

import com.joao.locacao_equipamentos.entidades.Cliente;
import com.joao.locacao_equipamentos.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ClienteService {
    private ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente salvar(Cliente cliente) {
        if (cliente.getNome() == null || cliente.getEmail() == null ||
                cliente.getCpf() == null || cliente.getTelefone() == null) {
            throw new RuntimeException("Todos os campos são obrigatórios");
        }


        return repository.salvar(cliente);
    }

    public List<Cliente> listar() {
        return repository.listar();
    }

    public Cliente buscarPorId(Long id) {
        return repository.buscarPorId(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public Cliente atualizar(Long id, Cliente cliente) {
        if (cliente.getNome() == null || cliente.getEmail() == null ||
                cliente.getCpf() == null || cliente.getTelefone() == null) {
            throw new RuntimeException("Todos os campos são obrigatórios");
        }
        return repository.atualizar(id, cliente);
    }

    public void deletar(Long id) {
        repository.deletar(id);
    }
}