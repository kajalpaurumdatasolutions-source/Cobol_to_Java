package org.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.entity.ItemProfile;
import org.entity.ItemProfileId;

import java.util.List;

@Transactional
public class ItemProfileRepositoryImpl implements ItemProfileRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public void save(ItemProfile itemProfile) {
        em.persist(itemProfile);
    }

    @Override
    public ItemProfile findById(ItemProfileId id) {
        return em.find(ItemProfile.class, id);
    }

    @Override
    public List<ItemProfile> findAll() {
        return em.createQuery("SELECT i FROM ItemProfile i", ItemProfile.class)
                .getResultList();
    }

    @Override
    public void delete(ItemProfile itemProfile) {
        em.remove(em.contains(itemProfile) ? itemProfile : em.merge(itemProfile));
    }
}
