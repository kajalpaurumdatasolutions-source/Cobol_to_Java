package org.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.entity.OrderDataDetail;
import org.entity.OrderDataDetailId;

import java.util.List;

public class OrderDataDetailRepositoryImpl implements OrderDataDetailRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void save(OrderDataDetail orderDataDetail) {
        em.persist(orderDataDetail);
    }

    @Override
    public OrderDataDetail findById(OrderDataDetailId id) {
        return em.find(OrderDataDetail.class, id);
    }

    @Override
    public List<OrderDataDetail> findAll() {
        return em.createQuery("SELECT i FROM OrderDataDetail i", OrderDataDetail.class)
                .getResultList();
    }

    @Override
    public void delete(OrderDataDetail orderDataDetail) {
        em.remove(em.contains(orderDataDetail) ? orderDataDetail : em.merge(orderDataDetail));
    }
}
