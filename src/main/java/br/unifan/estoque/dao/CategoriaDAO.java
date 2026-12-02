package br.unifan.estoque.dao;

import br.unifan.estoque.model.Categoria;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class CategoriaDAO extends GenericDAO<Categoria> {

    public CategoriaDAO(EntityManager em) {
        super(em, Categoria.class);
    }

    public Optional<Categoria> buscarPorNome(String nome) {
        return em.createQuery("select c from Categoria c where lower(c.nome) = lower(:nome)", Categoria.class)
                .setParameter("nome", nome)
                .getResultStream().findFirst();
    }

    public List<Categoria> listarOrdenado() {
        return em.createQuery("select c from Categoria c order by c.nome", Categoria.class).getResultList();
    }
}