package org.entity;
import java.io.Serializable;
import java.util.Objects;

public class OrderDataDetailId implements Serializable {
    public int headerId;

    public OrderDataDetailId(){}
    public OrderDataDetailId(int headerId){
        this.headerId = headerId;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderDataDetailId odd)) return false;
        return Objects.equals(headerId, odd.headerId);
    }
    @Override
    public int hashCode() {
        return Objects.hash(headerId);
    }

}
