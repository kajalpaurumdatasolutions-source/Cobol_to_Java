package org.repository;

import org.entity.Orderdataheader;
import org.entity.OrderDataHeaderId;

import java.util.List;

public interface OrderDataHeaderRepository {

    void save(Orderdataheader orderDataHeader);
    Orderdataheader findById(OrderDataHeaderId id);
    List<Orderdataheader> findAll();
    void delete(Orderdataheader orderDataHeader);
}
