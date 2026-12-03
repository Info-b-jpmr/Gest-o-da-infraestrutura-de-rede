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
@Table(name="conexao")
public class Conexao {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="porta")
    private String porta;

    @Column(name="codigo_cabo")
    private String codigo_porta;

    @Column(name="status")
    private String status;
    
    @ManyToOne 
    @JoinColumn(name="equipamento_id")
    private Equipamento equipamento;

    @ManyToOne 
    @JoinColumn(name="pontorede_id")
    private PontoRede pontoRede;

    public Conexao() {
    }

    public Conexao(Integer id, String porta, String codigo_porta, String status, Equipamento equipamento,
            PontoRede pontoRede) {
        this.id = id;
        this.porta = porta;
        this.codigo_porta = codigo_porta;
        this.status = status;
        this.equipamento = equipamento;
        this.pontoRede = pontoRede;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPorta() {
        return porta;
    }

    public void setPorta(String porta) {
        this.porta = porta;
    }

    public String getCodigo_porta() {
        return codigo_porta;
    }

    public void setCodigo_porta(String codigo_porta) {
        this.codigo_porta = codigo_porta;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Equipamento getEquipamento() {
        return equipamento;
    }

    public void setEquipamento(Equipamento equipamento) {
        this.equipamento = equipamento;
    }

    public PontoRede getPontoRede() {
        return pontoRede;
    }

    public void setPontoRede(PontoRede pontoRede) {
        this.pontoRede = pontoRede;
    }

}
