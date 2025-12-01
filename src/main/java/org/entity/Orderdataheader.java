package org.entity;
import lombok.NoArgsConstructor;
import lombok.Data;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ORDER_DATA_HEADER")
@IdClass(OrderDataHeaderId.class)
public class Orderdataheader {

    @Id
    @Column(name = "HEADER_ID", nullable = false)
    private int headerId;

    @Id
    @Column(name = "ITEM_NO", length = 45, nullable = false)
    private String itemNo;

    @Column(name = "QTY", precision = 12, scale = 2, nullable = false)
    private BigDecimal qty;

    @Column(name = "ORIG_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal origPrice;

    @Column(name = "COST_USED_FOR_PRICING", precision = 12, scale = 3, nullable = false)
    private BigDecimal costUsedForPricing;

    @Column(name = "ORIG_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal origCost;

    @Column(name = "FINAL_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal finalCost;

    @Column(name = "REBATE_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal rebateCost;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDate creationTmsTmp;

    @Column(name = "CREATION_USERID", length = 8, nullable = false)
    private String creationUserid;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDate lastUpdTmstmp;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private String lastUpdUserid;

}
