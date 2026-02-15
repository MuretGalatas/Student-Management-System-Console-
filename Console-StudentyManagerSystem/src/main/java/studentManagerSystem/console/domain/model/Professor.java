/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentManagerSystem.console.domain.model;

import jakarta.persistence.*;
import studentManagerSystem.console.domain.enum_.Perfil;

/**
 *
 * @author muret
 */
@Entity
@Table(name = "professor")
public class Professor extends Pessoa {

    @Column(nullable = false, length = 150)
    private String especialidade;
//    @ManyToOne(optional = false)
//    @JoinColumn(name = "disciplina_id", nullable = true)
//    private Disciplina disciplina;
    @OneToOne(optional = false)
    @JoinColumn(name = "utilizador_id", nullable = false)
    private Utilizador utilizador;

    public Professor(String nome,
            String contacto,
            String email,
            String especialidade) {
        this.nome = nome;
        this.contacto = contacto;
        this.email = email;
        this.especialidade = especialidade;
        utilizador = new Utilizador(nome,
                String.valueOf("angola123"),
                Perfil.PROFESSOR);
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public Utilizador getUtilizador() {
        return utilizador;
    }

    public void setUtilizador(Utilizador utilizador) {
        this.utilizador = utilizador;
    }
}
