package br.unifan.estoque.model;

import br.unifan.estoque.exception.EstoqueException;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "material")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String nome;

    @ManyToOne(optional = false)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    private int unidadesPorPacote;
    private int pacotesFechados;
    private int pacotesAbertos;
    private int unidadesAbertas;

    @OneToMany(mappedBy = "material")
    private List<Movimentacao> movimentacoes = new ArrayList<>();

    protected Material() {
    }

    protected Material(String nome, Categoria categoria) {
        this.nome = nome;
        this.categoria = categoria;
    }

    public abstract boolean isFerramentaMaquina();

    // ---------- regras de negócio ----------

    public void receberPacotes(int pacotes, int unidadesPorPacote) {
        if (pacotes <= 0) {
            throw new EstoqueException("A quantidade de pacotes deve ser maior que zero.");
        }
        if (unidadesPorPacote > 0) {
            setUnidadesPorPacote(unidadesPorPacote);
        }
        this.pacotesFechados += pacotes;
    }

    public void retirarPacotesFechados(int pacotes) {
        if (pacotes <= 0) {
            throw new EstoqueException("A quantidade de pacotes deve ser maior que zero.");
        }
        if (pacotes > pacotesFechados) {
            throw new EstoqueException("Estoque insuficiente de \"" + nome + "\": há "
                    + pacotesFechados + " pacote(s) fechado(s) e você tentou retirar " + pacotes + ".");
        }
        this.pacotesFechados -= pacotes;
    }

    public void retirarUnidadesAbertas(int unidades) {
        if (unidades <= 0) {
            throw new EstoqueException("A quantidade de unidades deve ser maior que zero.");
        }
        int falta = unidades - unidadesAbertas;
        if (falta > 0) {
            if (unidadesPorPacote <= 0) {
                throw new EstoqueException("Não há unidades abertas suficientes de \"" + nome
                        + "\" e as unidades por pacote não foram informadas. Edite o material no Estoque.");
            }
            int abrir = (falta + unidadesPorPacote - 1) / unidadesPorPacote;
            if (abrir > pacotesFechados) {
                throw new EstoqueException("Estoque insuficiente de \"" + nome + "\": há "
                        + unidadesAbertas + " unidade(s) aberta(s) e " + pacotesFechados
                        + " pacote(s) fechado(s) (" + unidadesPorPacote + " un. cada).");
            }
            pacotesFechados -= abrir;
            unidadesAbertas += abrir * unidadesPorPacote;
        }
        unidadesAbertas -= unidades;
        atualizarPacotesAbertos();
    }

    private void atualizarPacotesAbertos() {
        if (unidadesAbertas <= 0) {
            pacotesAbertos = 0;
        } else if (unidadesPorPacote > 0) {
            pacotesAbertos = (unidadesAbertas + unidadesPorPacote - 1) / unidadesPorPacote;
        } else {
            pacotesAbertos = 1;
        }
    }

    // ---------- getters / setters ----------

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public int getUnidadesPorPacote() {
        return unidadesPorPacote;
    }

    public void setUnidadesPorPacote(int unidadesPorPacote) {
        if (unidadesPorPacote < 0) {
            throw new EstoqueException("Unidades por pacote não pode ser negativo.");
        }
        this.unidadesPorPacote = unidadesPorPacote;
        atualizarPacotesAbertos();
    }

    public int getPacotesFechados() {
        return pacotesFechados;
    }

    public int getPacotesAbertos() {
        return pacotesAbertos;
    }

    public int getUnidadesAbertas() {
        return unidadesAbertas;
    }

    @Override
    public String toString() {
        return nome;
    }
}