package org.entity;

import java.io.Serializable;
import java.util.Objects;

public class OrderDataOrderId implements Serializable {
    public String miLoc;

    public OrderDataOrderId(){}
    public OrderDataOrderId(String miLoc){
        this.miLoc = miLoc;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderDataOrderId odo)) return false;
        return Objects.equals(miLoc, odo.miLoc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(miLoc);
    }
}

