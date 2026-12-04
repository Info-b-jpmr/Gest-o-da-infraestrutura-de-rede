package br.com.senai.infob.backend.gestao_rede.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.gestao_rede.models.PontoRede;
import br.com.senai.infob.backend.gestao_rede.repositories.PontoRedeRepository;

@Service 
public class PontoRedeService {
    
    @Autowired 
    private PontoRedeRepository pontoRedeRepository;

    public long contar(){
        return pontoRedeRepository.count();
    }

    public List<PontoRede> listar() {
        return pontoRedeRepository.findAll();
    }

    public PontoRede buscarPorId(Integer id) {
        return pontoRedeRepository.findById(id).get();
    }

    public PontoRede salvar(PontoRede pontoRede) {
        return pontoRedeRepository.save(pontoRede);
    }

    public PontoRede atualizar(Integer id,PontoRede pontoRede) {
        return pontoRedeRepository.save(pontoRede);
    }

    public void delete(Integer id) {
        pontoRedeRepository.deleteById(id);
    }
}
