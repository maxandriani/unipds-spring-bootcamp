package br.dev.maxandriani.spring_bootcamp.entities.conferencias;

import br.dev.maxandriani.spring_bootcamp.entities.autorizacao.Usuario;
import jakarta.persistence.Embeddable;
import jakarta.persistence.ManyToOne;

@Embeddable
public class InscricaoId {
    
    @ManyToOne
    private Usuario usuario;

    @ManyToOne
    private Sessao sessao;

    public Usuario getUsuario() {
        return usuario;
    }
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    public Sessao getSessao() {
        return sessao;
    }
    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }

    
}
