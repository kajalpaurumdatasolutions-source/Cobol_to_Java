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
@Table(name = "PLANPRODUCTS")
@IdClass(PlanProductsId.class)

public class PlanProducts {
    @Id
    @Column(name = "PLAN_ID", nullable = false)
    private Integer planId;

    @Column(name = "MFR_CTL_NO", length = 5, nullable = false)
    private String mfrCtlNo;

    @Column(name = "PROD_TYPE", length = 10, nullable = false)
    private String prodType;

    @Column(name = "PROD_ID", length = 30, nullable = false)
    private String prodId;

    @Column(name = "PROD_DESC", length = 100, nullable = false)
    private String prodDesc;

    @Column(name = "INCLUDE", length = 1, nullable = false)
    private String include;

    @Column(name = "CALC_TYPE", length = 1, nullable = false)
    private String calcType;

    @Column(name = "PERCENT", precision = 9, scale = 3, nullable = false)
    private BigDecimal percent;

    @Column(name = "NET_VALUE", precision = 12, scale = 3, nullable = false)
    private BigDecimal netValue;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDateTime creationTmstmp;

    @Column(name = "CREATION_USERID", length = 8, nullable = false)
    private String creationUserId;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDateTime lastUpdTmstmp;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private String lastUpdUserId;

    @Column(name = "IMPORT_FILE", length = 255, nullable = false)
    private String importFile;

    @Column(name = "S_CALC_TYPE", length = 1, nullable = false)
    private String sCalcType;

    @Column(name = "S_PERCENT", precision = 9, scale = 3, nullable = false)
    private BigDecimal sPercent;

    @Column(name = "S_NET_VALUE", precision = 12, scale = 3, nullable = false)
    private BigDecimal sNetValue;

    @Column(name = "GLOBAL_EXCEPT_OVERRIDE", length = 1, insertable = false, updatable = false, nullable = false)
    private String globalExceptOverride = "N";
}
