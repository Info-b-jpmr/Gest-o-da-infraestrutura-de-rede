package br.com.senai.infob.backend.gestao_rede.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.gestao_rede.models.Chamado;
import br.com.senai.infob.backend.gestao_rede.repositories.ChamadoRepository;


@Service 
public class ChamadoService {
    
    @Autowired 
    private ChamadoRepository chamadoRepository;

    public long contar(){
        return chamadoRepository.count();
    }

    public List<Chamado> listar() {
        return chamadoRepository.findAll();
    }

    public Chamado buscarPorId(Integer id) {
        return chamadoRepository.findById(id).get();
    }

    public Chamado salvar(Chamado chamado) {
        return chamadoRepository.save(chamado);
    }

    public Chamado atualizar(Integer id,Chamado chamado) {
        return chamadoRepository.save(chamado);
    }

    public void delete(Integer id) {
        chamadoRepository.deleteById(id);
    }
}
