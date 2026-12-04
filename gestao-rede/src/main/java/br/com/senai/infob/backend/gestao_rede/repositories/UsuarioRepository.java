package br.com.senai.infob.backend.gestao_rede.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.senai.infob.backend.gestao_rede.models.Usuario;



public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    
    @Query (value="select * from usuario where email = :email", nativeQuery=true)
    Usuario findByEmail(String email);
}
