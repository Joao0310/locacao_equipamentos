package com.joao.locacao_equipamentos.controller;

import com.joao.locacao_equipamentos.entidades.Locacao;
import com.joao.locacao_equipamentos.service.LocacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locacoes")
public class LocacaoController {
    private LocacaoService service;

    public LocacaoController(LocacaoService service) {
        this.service = service;
    }

    @PostMapping
    public Locacao criar(@RequestBody Locacao locacao) {
        return service.salvar(locacao);
    }

    @GetMapping
    public List<Locacao> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Locacao buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Locacao atualizar(@PathVariable Long id, @RequestBody Locacao locacao) {
        return service.atualizar(id, locacao);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}