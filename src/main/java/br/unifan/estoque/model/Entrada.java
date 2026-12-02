package br.unifan.estoque.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "entrada")
public class Entrada extends Movimentacao {

    private int unidadesPorPacote;

    protected Entrada() {
    }

    public Entrada(Material material, Pessoa recebedor, String emissor,
                   LocalDateTime dataHora, int pacotes, int unidadesPorPacote) {
        super(material, recebedor, emissor, dataHora, pacotes);
        this.unidadesPorPacote = unidadesPorPacote;
    }

    @Override
    public String getTipoMovimentacao() {
        return "Entrada";
    }

    public int getUnidadesPorPacote() {
        return unidadesPorPacote;
    }
}