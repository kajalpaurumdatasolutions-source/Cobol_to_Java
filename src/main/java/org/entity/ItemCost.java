package org.entity;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ITEM_COST")
@IdClass(ItemCostId.class)

public class ItemCost {

    @Id
    @Column(name = "CORP_MI_LOC", length = 4, nullable = false)
    private String corpMiLoc;

    @Id
    @Column(name = "ITEM_NO", length = 8, nullable = false)
    private String itemNo;

    @Column(name = "COST_CODE", length = 1, nullable = false)
    private String costCode;

    @Column(name = "COSTING_GROUP_NO", length = 3, nullable = false)
    private String costingGroupNo;

    @Column(name = "COSTING_SEQ_NO", nullable = false)
    private String costingSeqNo;

    @Column(name = "IC", precision = 12, scale = 3, nullable = false)
    private BigDecimal ic;

    @Column(name = "ITEM_UOM", length = 2, nullable = false)
    private String itemUom;

    @Column(name = "ITEM_WEIGHT", precision = 7, scale = 2, nullable = false)
    private BigDecimal itemWeight;

    @Column(name = "LABOR_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal laborCost;

    @Column(name = "LIST_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal listPrice;

    @Column(name = "MATERIAL_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal materialCost;

    @Column(name = "OBSOLETE_FLAG", length = 1, nullable = false)
    private String obsoleteFlag;

    @Column(name = "POP_CODE_CORP", length = 2, nullable = false)
    private String popCodeCorp;

    @Column(name = "PRE_COST_CHG_DATE", nullable = false)
    private LocalDate preCostChgDate;

    @Column(name = "PRE_IC", precision = 12, scale = 3, nullable = false)
    private BigDecimal preIc;

    @Column(name = "PRE_LIST_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal preListPrice;

    @Column(name = "PRE_MICOST", precision = 12, scale = 3, nullable = false)
    private BigDecimal preMicost;

    @Column(name = "PRE_PRICE_IN", precision = 12, scale = 3, nullable = false)
    private BigDecimal prepriceIn;

    @Column(name = "PRE_VND_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal preVndCost;

    @Column(name = "REAL_COST_CHG_DATE", nullable = false)
    private LocalDate realCostChgDate;

    @Column(name = "TRANSFER_MIN_QTY", length = 9, nullable = false)
    private DecimalFormat transferMinQty;

    @Column(name = "TRANSFER_UOM", length = 2, nullable = false)
    private String transferUom;

    @Column(name = "TRANSFER_WEIGHT", precision = 8, scale = 2, nullable = false)
    private BigDecimal transferWeight;

    @Column(name = "TRANSFER_WT_UOM", length = 2, nullable = false)
    private String transferWtUom;

    @Column(name = "VND_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal vndCost;

    @Column(name = "CREATION_USERID", length = 8, nullable = false)
    private String creationUserid;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDateTime creationTmstmp;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private DecimalFormat lastUpdUserid;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDateTime lastUpdTmstmp;

    @Column(name = "MICOST", precision = 12, scale = 3, nullable = false)
    private DecimalFormat micost;

    @Column(name = "OBSOLETE_EFF_DATE", nullable = false)
    private LocalDate obsoleteEffDate;

    @Column(name = "MARKET_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal marketPrice;

    @Column(name = "MARKET_PRICE_UPD", length = 1, nullable = false)
    private String marketPriceUpd;

    @Column(name = "OEM_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal oemPrice;

    @Column(name = "PRE_OEM_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal preOemPrice;

    @Column(name = "EXCLUDE_FROM_TAX", length = 1, nullable = false)
    private String excludeFromTax;

    @Column(name = "ZERO_MICOST ", length = 1, nullable = false)
    private String zeroMicost;

    @Column(name = "PPIF_DIM_UOM ", length = 2, nullable = false)
    private String pPifDimUom;

    @Column(name = "PPIF_LENGTH", precision = 11, scale = 4, nullable = false)
    private BigDecimal pPifLength;

    @Column(name = "PPIF_WIDTH", precision = 11, scale = 4, nullable = false)
    private BigDecimal pPifWidth;

    @Column(name = "PPIF_HEIGHT", precision = 11, scale = 4, nullable = false)
    private BigDecimal pPifHeight;

    @Column(name = "MFR_ITEM_UOM ", length = 2, nullable = false)
    private String mfrItemUom;
}
