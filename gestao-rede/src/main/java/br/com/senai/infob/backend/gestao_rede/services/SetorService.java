package br.com.senai.infob.backend.gestao_rede.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.gestao_rede.models.Setor;
import br.com.senai.infob.backend.gestao_rede.repositories.SetorRepository;

@Service 
public class SetorService {
    
    @Autowired 
    private SetorRepository setorRepository;

    public long contar(){
        return setorRepository.count();
    }

    public List<Setor> listar() {
        return setorRepository.findAll();
    }

    public Setor buscarPorId(Integer id) {
        return setorRepository.findById(id).get();
    }

    public Setor salvar(Setor setor) {
        return setorRepository.save(setor);
    }

    public Setor atualizar(Integer id,Setor setor) {
        return setorRepository.save(setor);
    }

    public void delete(Integer id) {
        setorRepository.deleteById(id);
    }
}
