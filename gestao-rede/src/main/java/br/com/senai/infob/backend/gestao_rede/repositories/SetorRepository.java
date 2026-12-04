package br.com.senai.infob.backend.gestao_rede.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.infob.backend.gestao_rede.models.Setor;

public interface SetorRepository extends JpaRepository<Setor, Integer>{
    
}
