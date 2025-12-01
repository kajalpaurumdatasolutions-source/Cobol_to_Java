package org.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.entity.ItemCost;
import org.entity.ItemCostId;
import java.util.List;

@Transactional
public class ItemCostRepositoryImpl implements ItemCostRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void save(ItemCost itemCost) {
        em.persist(itemCost);
    }

    @Override
    public ItemCost findById(ItemCostId id) {
        return em.find(ItemCost.class, id);
    }

    @Override
    public List<ItemCost> findAll() {
        return em.createQuery("SELECT i FROM ItemCost i", ItemCost.class)
                .getResultList();
    }

    @Override
    public void delete(ItemCost itemCost) {
        em.remove(em.contains(itemCost) ? itemCost : em.merge(itemCost));
    }
}