package org.entity;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "PLANCUSTOMERS")
@IdClass(PlanCustomerId.class)

public class PlanCustomer {

    @Id
    @Column(name = "PLAN_ID", nullable = false)
    private Integer planId;

    @Column(name = "MI_LOC", length = 4, nullable = false)
    private String miLoc;

    @Column(name = "CUSTOMER_NO", length = 8, nullable = false)
    private String customerNo;

    @Column(name = "INCLUDE", length = 1, nullable = false)
    private String include;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDateTime creationTmstmp;

    @Column(name = "CREATION_USERID", length = 8, nullable = false)
    private String creationUserId;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDateTime lastUpdTmstmp;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private String lastUpdUserId;

    @Column(name = "START_DATE", insertable = false, updatable = false, nullable = false)
    private LocalDate startDate = LocalDate.of(1900, 1, 1); // Java default

    @Column(name = "END_DATE", insertable = false, updatable = false, nullable = false)
    private LocalDate endDate = LocalDate.of(1900, 1, 1);   // Java default

    @Column(name = "REBATE_PCT", precision = 9, scale = 3, nullable = false)
    private BigDecimal rebatePct;

}
