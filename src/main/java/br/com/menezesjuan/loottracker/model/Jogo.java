package br.com.menezesjuan.loottracker.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Um jogo do meu catálogo.
 *
 * Além dos dados óbvios (título, plataforma, status e nota), cada jogo
 * guarda a curiosidade histórica por trás dele — é o coração do Loot
 * Histórico e o motivo de este projeto existir.
 */
@Entity
@Table(name = "jogos")
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    private String plataforma;

    // STRING grava o nome do enum ("ZERADO") no banco, e não a posição
    // dele na lista. Se eu reordenar o enum um dia, os dados antigos
    // continuam fazendo sentido.
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusJogo status;

    // Integer (e não int) porque jogo que ainda não joguei não tem nota:
    // null diz "sem nota", enquanto 0 diria "nota zero".
    private Integer nota;

    // TEXT porque curiosidade histórica não cabe em 255 caracteres.
    @Column(columnDefinition = "TEXT")
    private String curiosidadeHistorica;

    // O JPA exige um construtor sem argumentos para montar o objeto
    // a partir das linhas do banco.
    public Jogo() {
    }

    public Jogo(String titulo, String plataforma, StatusJogo status,
                Integer nota, String curiosidadeHistorica) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.status = status;
        this.nota = nota;
        this.curiosidadeHistorica = curiosidadeHistorica;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public StatusJogo getStatus() {
        return status;
    }

    public void setStatus(StatusJogo status) {
        this.status = status;
    }

    public Integer getNota() {
        return nota;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }

    public String getCuriosidadeHistorica() {
        return curiosidadeHistorica;
    }

    public void setCuriosidadeHistorica(String curiosidadeHistorica) {
        this.curiosidadeHistorica = curiosidadeHistorica;
    }
}
