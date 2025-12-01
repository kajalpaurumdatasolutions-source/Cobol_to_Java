package org.entity;
import java.io.Serializable;
import java.util.Objects;

public class ItemCostId implements Serializable {
    public String corpMiLoc;
    public String itemNo;

    public ItemCostId(){}
    public ItemCostId(String corpMiLoc, String itemNo) {
        this.corpMiLoc = corpMiLoc;
        this.itemNo = itemNo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ItemCostId ics)) return false;
        return Objects.equals(corpMiLoc, ics.corpMiLoc) &&
                Objects.equals(itemNo, ics.itemNo);
    }
    @Override
    public int hashCode() {
        return Objects.hash(corpMiLoc, itemNo);
    }
}
