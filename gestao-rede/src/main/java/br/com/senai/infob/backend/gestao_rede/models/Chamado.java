package br.com.senai.infob.backend.gestao_rede.models;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name="chamado")
public class Chamado {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="descricao")
    private String descricao;

    @Column(name="prioridade")
    private String prioridade;

    @Column(name="status")
    private String status;

    @Column(name="tempoabertura")
    private LocalDateTime tempoabertura;

    @Column(name="dataagendada")
    private LocalDateTime dataagendada;

    @Column(name="tempoparada")
    private Integer tempoparada;
    
    @ManyToOne 
    @JoinColumn(name="id_solicitante")
    private Usuario solicitante;

    @ManyToOne 
    @JoinColumn(name="id_tecnico")
    private Usuario tecnico;

    @ManyToMany 
    @JoinTable(
        name="chamado_equipamento",
        joinColumns = @JoinColumn(name="chamado_id",referencedColumnName="id"),
        inverseJoinColumns = @JoinColumn(name="equipamento_id",referencedColumnName="id")
    )
    private List<Equipamento> equipamento;

    public Chamado() {
    }

    public Chamado(Integer id, String descricao, String prioridade, String status, LocalDateTime tempoabertura,
            LocalDateTime dataagendada, Integer tempoparada, Usuario solicitante, Usuario tecnico,
            List<Equipamento> equipamento) {
        this.id = id;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.status = status;
        this.tempoabertura = tempoabertura;
        this.dataagendada = dataagendada;
        this.tempoparada = tempoparada;
        this.solicitante = solicitante;
        this.tecnico = tecnico;
        this.equipamento = equipamento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getTempoabertura() {
        return tempoabertura;
    }

    public void setTempoabertura(LocalDateTime tempoabertura) {
        this.tempoabertura = tempoabertura;
    }

    public LocalDateTime getDataagendada() {
        return dataagendada;
    }

    public void setDataagendada(LocalDateTime dataagendada) {
        this.dataagendada = dataagendada;
    }

    public Integer getTempoparada() {
        return tempoparada;
    }

    public void setTempoparada(Integer tempoparada) {
        this.tempoparada = tempoparada;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Usuario solicitante) {
        this.solicitante = solicitante;
    }

    public Usuario getTecnico() {
        return tecnico;
    }

    public void setTecnico(Usuario tecnico) {
        this.tecnico = tecnico;
    }

    public List<Equipamento> getEquipamento() {
        return equipamento;
    }

    public void setEquipamento(List<Equipamento> equipamento) {
        this.equipamento = equipamento;
    }
}
