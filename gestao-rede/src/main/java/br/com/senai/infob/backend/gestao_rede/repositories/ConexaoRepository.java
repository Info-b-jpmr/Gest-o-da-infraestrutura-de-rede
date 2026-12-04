package br.com.senai.infob.backend.gestao_rede.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.infob.backend.gestao_rede.models.Conexao;

public interface ConexaoRepository extends JpaRepository<Conexao, Integer>{
    
}
