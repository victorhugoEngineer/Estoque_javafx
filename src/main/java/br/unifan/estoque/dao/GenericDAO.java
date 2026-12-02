package br.unifan.estoque.dao;

import jakarta.persistence.EntityManager;

import java.util.List;

public abstract class GenericDAO<T> {

    protected final EntityManager em;
    private final Class<T> classe;

    protected GenericDAO(EntityManager em, Class<T> classe) {
        this.em = em;
        this.classe = classe;
    }

    public T salvar(T entidade) {
        em.persist(entidade);
        return entidade;
    }

    public T atualizar(T entidade) {
        return em.merge(entidade);
    }

    public T buscarPorId(Long id) {
        return em.find(classe, id);
    }

    public List<T> listarTodos() {
        return em.createQuery("select e from " + classe.getSimpleName() + " e", classe).getResultList();
    }

    public void remover(T entidade) {
        em.remove(em.contains(entidade) ? entidade : em.merge(entidade));
    }
}