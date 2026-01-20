package br.dev.maxandriani.spring_bootcamp.entities.conferencias;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "inscricoes")
public class Inscricao {

    @Id
    private InscricaoId id;
    
    @Column(nullable = false)
    private LocalDateTime dataInscricao;

    @Column(nullable = false, columnDefinition = "integer default 1")
    private Integer nivel;

    @Column(nullable = false)
    private UUID codigo;

    public InscricaoId getId() {
        return id;
    }

    public void setId(InscricaoId id) {
        this.id = id;
    }

    public LocalDateTime getDataInscricao() {
        return dataInscricao;
    }
    public void setDataInscricao(LocalDateTime dataInscricao) {
        this.dataInscricao = dataInscricao;
    }
    public Integer getNivel() {
        return nivel;
    }
    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }
    
    public UUID getCodigo() {
        return codigo;
    }

    public void setCodigo(UUID codigo) {
        this.codigo = codigo;
    }
}
