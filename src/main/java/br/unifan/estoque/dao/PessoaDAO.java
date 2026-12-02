package br.unifan.estoque.dao;

import br.unifan.estoque.model.Pessoa;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class PessoaDAO extends GenericDAO<Pessoa> {

    public PessoaDAO(EntityManager em) {
        super(em, Pessoa.class);
    }

    public Optional<Pessoa> buscarPorNome(String nome) {
        return em.createQuery("select p from Pessoa p where lower(p.nome) = lower(:nome)", Pessoa.class)
                .setParameter("nome", nome)
                .getResultStream().findFirst();
    }

    public List<Pessoa> listarOrdenado() {
        return em.createQuery("select p from Pessoa p order by p.nome", Pessoa.class).getResultList();
    }
}