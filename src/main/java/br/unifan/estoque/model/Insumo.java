package br.unifan.estoque.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "insumo")
public class Insumo extends Material {

    protected Insumo() {
    }

    public Insumo(String nome, Categoria categoria) {
        super(nome, categoria);
    }

    @Override
    public boolean isFerramentaMaquina() {
        return false;
    }
}