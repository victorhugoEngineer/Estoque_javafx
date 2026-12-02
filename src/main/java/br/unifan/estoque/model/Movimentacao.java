package br.unifan.estoque.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "movimentacao")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "material_id")
    private Material material;

    @ManyToOne(optional = false)
    @JoinColumn(name = "pessoa_id")
    private Pessoa pessoa;

    @Column(length = 120)
    private String emissor;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Column(nullable = false)
    private int pacotes;

    protected Movimentacao() {
    }

    protected Movimentacao(Material material, Pessoa pessoa, String emissor,
                           LocalDateTime dataHora, int pacotes) {
        this.material = material;
        this.pessoa = pessoa;
        this.emissor = emissor;
        this.dataHora = dataHora;
        this.pacotes = pacotes;
    }

    public abstract String getTipoMovimentacao();

    public Long getId() {
        return id;
    }

    public Material getMaterial() {
        return material;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public String getEmissor() {
        return emissor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public int getPacotes() {
        return pacotes;
    }
}