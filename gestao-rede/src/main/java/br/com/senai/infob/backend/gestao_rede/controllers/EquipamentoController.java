package br.com.senai.infob.backend.gestao_rede.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.infob.backend.gestao_rede.models.Equipamento;
import br.com.senai.infob.backend.gestao_rede.services.EquipamentoService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping ("/equipamento")
public class EquipamentoController {
    
    @Autowired 
    private EquipamentoService equipamentoService;
    
    @GetMapping ("/contar")
    public long contar() {
        return equipamentoService.contar();
    }

    @GetMapping ("/listar")
    public List<Equipamento> listar() {
        return equipamentoService.listar();
    }

    @GetMapping ("/buscar-por-id")
    public Equipamento buscarPorId(@PathVariable Integer id) {
        return equipamentoService.buscarPorId(id);
    }

    @PostMapping ("/abrir-chamado")
    public Equipamento salvar(@RequestBody Equipamento equipamento) {
        return equipamentoService.salvar(equipamento);
    }

    @PutMapping ("/atualizar/{id}")
    public Equipamento atualizar(@PathVariable Integer id, @RequestBody Equipamento equipamento) {
        return equipamentoService.atualizar(id, equipamento);
    }

    @DeleteMapping ("/Remover/{id}")
    public String remover(@PathVariable Integer id) {
        return "Equipamento em falta!";
    }
}
