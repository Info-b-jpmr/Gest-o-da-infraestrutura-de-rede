package br.com.senai.infob.backend.gestao_rede.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.infob.backend.gestao_rede.models.PontoRede;

public interface PontoRedeRepository extends JpaRepository<PontoRede, Integer>{
    
}
