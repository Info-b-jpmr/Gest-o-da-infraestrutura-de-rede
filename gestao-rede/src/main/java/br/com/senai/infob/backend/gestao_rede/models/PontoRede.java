package br.com.senai.infob.backend.gestao_rede.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name="pontorede")
public class PontoRede {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="codigo")
    private String codigo;

    @Column(name="localizacao")
    private String localizacao;

    @Column(name="status")
    private String status;

    @ManyToOne 
    @JoinColumn(name="setor_id")
    private Setor setor;
}
