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

import br.com.senai.infob.backend.gestao_rede.models.PontoRede;
import br.com.senai.infob.backend.gestao_rede.services.PontoRedeService;

@RestController 
@RequestMapping ("/ponto-rede")
public class PontoRedeController {
    
    @Autowired 
    private PontoRedeService pontoRedeService;

    @GetMapping ("/contar")
    public long contar() {
        return pontoRedeService.contar();
    }

    @GetMapping ("/listar")
    public List<PontoRede> listar() {
        return pontoRedeService.listar();
    }

        @GetMapping ("/buscar-por-id{id}")
    public PontoRede buscarPorId(@PathVariable Integer id) {
        return pontoRedeService.buscarPorId(id);
    }

    @PostMapping ("/cadastrar")
    public PontoRede salvar(@RequestBody PontoRede pontoRede) {
        return pontoRedeService.salvar(pontoRede);
    }

    @PutMapping ("/atualizar/{id}")
    public PontoRede atualizar(@PathVariable Integer id, @RequestBody PontoRede pontoRede) {
        return pontoRedeService.atualizar(id, pontoRede);
    }

    @DeleteMapping ("/Remover/{id}")
    public String remover(@PathVariable Integer id) {
        return "Ponto de rede deletado!";
    }
}
