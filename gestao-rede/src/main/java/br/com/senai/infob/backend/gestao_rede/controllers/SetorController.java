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

import br.com.senai.infob.backend.gestao_rede.models.Setor;
import br.com.senai.infob.backend.gestao_rede.services.SetorService;

@RestController 
@RequestMapping ("/setor")
public class SetorController {
    
    @Autowired 
    private SetorService setorService;

    @GetMapping ("/contar")
    public long contar() {
        return setorService.contar();
    }

    @GetMapping ("/listar")
    public List<Setor> listar() {
        return setorService.listar();
    }

    @GetMapping ("/buscar-por-id/{id}")
    public Setor buscarPorId(@PathVariable Integer id) {
        return setorService.buscarPorId(id);
    }

    @PostMapping ("/cadastrar")
    public Setor salvar(@RequestBody Setor setor) {
        return setorService.salvar(setor);
    }

    @PutMapping ("/atualizar/{id}")
    public Setor atualizar(@PathVariable Integer id, @RequestBody Setor setor) {
        return setorService.atualizar(id, setor);
    }

    @DeleteMapping ("/Remover/{id}")
    public String remover(@PathVariable Integer id) {
        return "Setor deletado!";
    }
}
