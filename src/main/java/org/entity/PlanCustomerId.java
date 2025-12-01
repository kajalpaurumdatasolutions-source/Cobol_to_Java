package org.entity;

import java.io.Serializable;
import java.util.Objects;

public class PlanCustomerId implements Serializable {
    public Integer planId;

    public PlanCustomerId(){}
    public PlanCustomerId(Integer planId){
        this.planId = planId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PlanCustomerId pci)) return false;
        return Objects.equals(planId, pci.planId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(planId);
    }
}
