package org.repository;

import org.entity.ItemCost;
import org.entity.ItemCostId;
import java.util.List;


public interface ItemCostRepository {

    void save(ItemCost itemCost);
    ItemCost findById(ItemCostId id);
    List<ItemCost> findAll();
    void delete(ItemCost itemCost);


}
