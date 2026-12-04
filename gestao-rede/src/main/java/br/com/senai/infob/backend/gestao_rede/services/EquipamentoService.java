package br.com.senai.infob.backend.gestao_rede.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.gestao_rede.models.Equipamento;
import br.com.senai.infob.backend.gestao_rede.repositories.EquipamentoRepository;

@Service 
public class EquipamentoService {
    
    @Autowired 
    private EquipamentoRepository equipamentoRepository;

    public long contar(){
        return equipamentoRepository.count();
    }

    public List<Equipamento> listar() {
        return equipamentoRepository.findAll();
    }

    public Equipamento buscarPorId(Integer id) {
        return equipamentoRepository.findById(id).get();
    }

    public Equipamento salvar(Equipamento equipamento) {
        return equipamentoRepository.save(equipamento);
    }

    public Equipamento atualizar(Integer id,Equipamento equipamento) {
        return equipamentoRepository.save(equipamento);
    }

    public void delete(Integer id) {
        equipamentoRepository.deleteById(id);
    }
}
