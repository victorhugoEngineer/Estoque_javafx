package br.unifan.estoque.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "saida")
public class Saida extends Movimentacao {

    private int unidades;

    @Column(length = 20)
    private String unidadeMedida;

    private boolean aberto;

    @Column(length = 255)
    private String finalidade;

    @Column(length = 500)
    private String observacao;

    protected Saida() {
    }

    public Saida(Material material, Pessoa retirante, String emissor, LocalDateTime dataHora,
                 int pacotes, int unidades, String unidadeMedida, boolean aberto,
                 String finalidade, String observacao) {
        super(material, retirante, emissor, dataHora, pacotes);
        this.unidades = unidades;
        this.unidadeMedida = unidadeMedida;
        this.aberto = aberto;
        this.finalidade = finalidade;
        this.observacao = observacao;
    }

    @Override
    public String getTipoMovimentacao() {
        return "Saída";
    }

    public int getUnidades() {
        return unidades;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public boolean isAberto() {
        return aberto;
    }

    public String getFinalidade() {
        return finalidade;
    }

    public String getObservacao() {
        return observacao;
    }
}