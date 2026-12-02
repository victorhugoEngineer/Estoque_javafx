package br.unifan.estoque.dao;

import br.unifan.estoque.model.Saida;
import jakarta.persistence.EntityManager;

import java.util.List;

public class SaidaDAO extends GenericDAO<Saida> {

    public SaidaDAO(EntityManager em) {
        super(em, Saida.class);
    }

    public List<Saida> buscar(String filtro) {
        return em.createQuery(
                        "select s from Saida s where lower(s.material.nome) like :f "
                                + "or lower(s.pessoa.nome) like :f or lower(s.finalidade) like :f "
                                + "order by s.dataHora desc", Saida.class)
                .setParameter("f", "%" + filtro.toLowerCase() + "%")
                .getResultList();
    }

    /** JPQL 2 (relatório): total retirado por material. Cada linha: [nome, pacotes, unidades]. */
    public List<Object[]> totalRetiradoPorMaterial() {
        return em.createQuery(
                        "select m.nome, sum(s.pacotes), sum(s.unidades) "
                                + "from Saida s join s.material m "
                                + "group by m.nome order by sum(s.pacotes) desc, m.nome", Object[].class)
                .getResultList();
    }
}