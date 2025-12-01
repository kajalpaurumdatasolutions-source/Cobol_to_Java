package org.entity;

import java.io.Serializable;
import java.util.Objects;

public class ItemProfileId implements Serializable {
    public String itemNo;
    public String mfrCTLNo;

    public ItemProfileId(){}
    public ItemProfileId(String itemNo, String mfrCTLNo) {
        this.itemNo = itemNo;
        this.mfrCTLNo = mfrCTLNo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ItemProfileId ipf)) return false;
        return Objects.equals(itemNo, ipf.itemNo) &&
                Objects.equals(mfrCTLNo, ipf.mfrCTLNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemNo, mfrCTLNo);
    }
}