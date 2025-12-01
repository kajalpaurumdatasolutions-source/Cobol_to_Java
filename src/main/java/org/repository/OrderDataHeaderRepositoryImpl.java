package org.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.entity.Orderdataheader;
import org.entity.OrderDataHeaderId;

import java.util.List;

public class OrderDataHeaderRepositoryImpl implements OrderDataHeaderRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public void save(Orderdataheader orderDataDetail) {
        em.persist(orderDataDetail);
    }

    @Override
    public Orderdataheader findById(OrderDataHeaderId id) {
        return em.find(Orderdataheader.class, id);
    }

    @Override
    public List<Orderdataheader> findAll() {
        return em.createQuery("SELECT i FROM Orderdataheader i", Orderdataheader.class)
                .getResultList();
    }

    @Override
    public void delete(Orderdataheader orderDataDetail) {
        em.remove(em.contains(orderDataDetail) ? orderDataDetail : em.merge(orderDataDetail));
    }
}
