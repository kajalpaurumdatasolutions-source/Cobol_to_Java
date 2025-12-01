package org.entity;

import java.io.Serializable;
import java.util.Objects;

public class OrderDataHeaderId implements Serializable
{
    public int headerId;
    public String itemNo;
    public OrderDataHeaderId(){}
    public OrderDataHeaderId(int headerId, String itemNo){
        this.headerId = headerId;
        this.itemNo = itemNo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderDataHeaderId odh)) return false;
        return headerId == odh.headerId && Objects.equals(itemNo, odh.itemNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(headerId, itemNo);
    }
}
