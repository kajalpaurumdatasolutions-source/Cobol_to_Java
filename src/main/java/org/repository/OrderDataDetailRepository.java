package org.repository;

import org.entity.OrderDataDetail;
import org.entity.OrderDataDetailId;
import java.util.List;

public interface OrderDataDetailRepository {
    
    void save(OrderDataDetail orderDataDetail);
    OrderDataDetail findById(OrderDataDetailId id);
    List<OrderDataDetail> findAll();
    void delete(OrderDataDetail orderDataDetail);
}
