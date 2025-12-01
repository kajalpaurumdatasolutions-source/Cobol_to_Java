package org.entity;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "PLANMI_LOCS")
@IdClass(PlanMiLocId.class)

public class PlanMiLoc {

    @Id
    @Column(name = "PLAN_ID", nullable = false)
    private Integer planId;

    @Column(name = "MI_LOC", length = 4, nullable = false)
    private String miLoc;

    @Column(name = "MI_LOC_LEVEL", length = 4, nullable = false)
    private String miLocLevel;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDateTime creationTmsTmp;

    @Column(name = "CREATION_USERID", length = 8, nullable = false)
    private String creationUserId;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDateTime lastUpdTmsTmp;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private String lastUpdUserId;
}
