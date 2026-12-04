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

import br.com.senai.infob.backend.gestao_rede.models.Chamado;
import br.com.senai.infob.backend.gestao_rede.services.ChamadoService;

@RestController 
@RequestMapping ("/chamado")
public class ChamadoController {
    
    @Autowired 
    private ChamadoService chamadoService;

    @GetMapping ("/contar")
    public long contar() {
        return chamadoService.contar();
    }

    @GetMapping ("/listar")
    public List<Chamado> listar() {
        return chamadoService.listar();
    }

    @GetMapping ("/buscar-por-id{id}")
    public Chamado buscarPorId(@PathVariable Integer id) {
        return chamadoService.buscarPorId(id);
    }

    @PostMapping ("/abrir-chamado")
    public Chamado salvar(@RequestBody Chamado chamado) {
        return chamadoService.salvar(chamado);
    }

    @PutMapping ("/atualizar/{id}")
    public Chamado atualizar(@PathVariable Integer id, @RequestBody Chamado chamado) {
        return chamadoService.atualizar(id, chamado);
    }

    @DeleteMapping ("/Remover/{id}")
    public String remover(@PathVariable Integer id) {
        return "Chamado executado com sucesso!";
    }
}
