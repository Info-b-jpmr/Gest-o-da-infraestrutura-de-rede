package br.com.senai.infob.backend.gestao_rede.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.infob.backend.gestao_rede.models.Conexao;
import br.com.senai.infob.backend.gestao_rede.services.ConexaoService;

@RestController 
@RequestMapping ("/conexao")
public class ConexaoController {
    
    @Autowired 
    private ConexaoService conexaoService;

    @GetMapping ("/contar")
    public long contar() {
        return conexaoService.contar();
    }

    @GetMapping ("/listar")
    public List<Conexao> listar() {
        return conexaoService.listar();
    }

    @GetMapping ("/buscar-por-id{id}")
    public Conexao buscarPorId(@PathVariable Integer id) {
        return conexaoService.buscarPorId(id);
    }

    @PostMapping ("/cadastrar")
    public Conexao salvar(@RequestBody Conexao conexao) {
        return conexaoService.salvar(conexao);
    }

    @PutMapping ("/atualizar/{id}")
    public Conexao atualizar(@PathVariable Integer id, @RequestBody Conexao conexao) {
        return conexaoService.atualizar(id, conexao);
    }

    @DeleteMapping ("/Remover/{id}")
    public String remover(@PathVariable Integer id) {
        return "Conexão deletada!";
    }
}
