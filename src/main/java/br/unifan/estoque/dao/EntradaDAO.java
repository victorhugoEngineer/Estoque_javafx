package br.unifan.estoque.dao;

import br.unifan.estoque.model.Entrada;
import jakarta.persistence.EntityManager;

import java.util.List;

public class EntradaDAO extends GenericDAO<Entrada> {

    public EntradaDAO(EntityManager em) {
        super(em, Entrada.class);
    }

    public List<Entrada> buscar(String filtro) {
        return em.createQuery(
                        "select e from Entrada e where lower(e.material.nome) like :f "
                                + "or lower(e.pessoa.nome) like :f order by e.dataHora desc", Entrada.class)
                .setParameter("f", "%" + filtro.toLowerCase() + "%")
                .getResultList();
    }
}