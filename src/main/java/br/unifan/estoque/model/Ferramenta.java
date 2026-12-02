package br.unifan.estoque.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "ferramenta")
public class Ferramenta extends Material {

    protected Ferramenta() {
    }

    public Ferramenta(String nome, Categoria categoria) {
        super(nome, categoria);
    }

    @Override
    public boolean isFerramentaMaquina() {
        return true;
    }
}