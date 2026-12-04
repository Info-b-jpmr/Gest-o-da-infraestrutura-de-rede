package br.com.senai.infob.backend.gestao_rede.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.gestao_rede.models.Conexao;
import br.com.senai.infob.backend.gestao_rede.repositories.ConexaoRepository;

@Service 
public class ConexaoService {
    
    @Autowired 
    private ConexaoRepository conexaoRepository;

    public long contar(){
        return conexaoRepository.count();
    }

    public List<Conexao> listar() {
        return conexaoRepository.findAll();
    }

    public Conexao buscarPorId(Integer id) {
        return conexaoRepository.findById(id).get();
    }

    public Conexao salvar(Conexao conexao) {
        return conexaoRepository.save(conexao);
    }

    public Conexao atualizar(Integer id,Conexao Conexao) {
        return conexaoRepository.save(Conexao);
    }

    public void delete(Integer id) {
        conexaoRepository.deleteById(id);
    }
}
