package org.repository;

import org.entity.ItemCost;
import org.entity.ItemProfile;
import org.entity.ItemProfileId;
import java.util.List;

public interface ItemProfileRepository {
    void save(ItemProfile itemProfile);
    ItemProfile findById(ItemProfileId id);
    List<ItemProfile> findAll();
    void delete(ItemProfile itemProfile);
}
