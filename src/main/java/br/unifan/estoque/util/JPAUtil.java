package br.unifan.estoque.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public final class JPAUtil {

    private static EntityManagerFactory fabrica;

    private JPAUtil() {
    }

    private static synchronized EntityManagerFactory fabrica() {
        if (fabrica == null) {
            fabrica = Persistence.createEntityManagerFactory("estoquePU");
        }
        return fabrica;
    }

    public static EntityManager criarEntityManager() {
        return fabrica().createEntityManager();
    }

    public static synchronized void fechar() {
        if (fabrica != null && fabrica.isOpen()) {
            fabrica.close();
        }
        fabrica = null;
    }
}