package br.unifan.estoque.dao;

import br.unifan.estoque.model.Material;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class MaterialDAO extends GenericDAO<Material> {

    public MaterialDAO(EntityManager em) {
        super(em, Material.class);
    }

    public Optional<Material> buscarPorNome(String nome) {
        return em.createQuery("select m from Material m where lower(m.nome) = lower(:nome)", Material.class)
                .setParameter("nome", nome)
                .getResultStream().findFirst();
    }

    public List<Material> listarOrdenado() {
        return em.createQuery("select m from Material m order by m.categoria.nome, m.nome", Material.class)
                .getResultList();
    }

    public long contarMovimentacoes(Long materialId) {
        return em.createQuery("select count(mv) from Movimentacao mv where mv.material.id = :id", Long.class)
                .setParameter("id", materialId)
                .getSingleResult();
    }

    /** JPQL 1 (relatório): materiais com poucos pacotes fechados. */
    public List<Material> estoqueBaixo(int limitePacotes) {
        return em.createQuery(
                        "select m from Material m where m.pacotesFechados <= :limite "
                                + "order by m.pacotesFechados, m.nome", Material.class)
                .setParameter("limite", limitePacotes)
                .getResultList();
    }
}