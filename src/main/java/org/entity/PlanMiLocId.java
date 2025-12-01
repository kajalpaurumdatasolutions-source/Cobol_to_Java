package org.entity;

import java.io.Serializable;
import java.util.Objects;

public class PlanMiLocId implements Serializable {
    public Integer planId;

    public PlanMiLocId(){}
    public PlanMiLocId(Integer planId){
        this.planId = planId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PlanMiLocId pmi)) return false;
        return Objects.equals(planId, pmi.planId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(planId);
    }
}