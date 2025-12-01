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
@Table(name = "ITEM_PROFILE")
@IdClass(ItemProfileId.class)

public class ItemProfile {

    @Id
    @Column(name = "ITEM_NO", length = 8, nullable = false)
    private String itemNo;

    @Id
    @Column(name = "MFR_CTL_NO", length = 5, nullable = false)
    private String mfrCTLNo;

    @Column(name = "MFG_PART_NO", length = 40, nullable = false)
    private String mfgPartNo;

    @Column(name = "EXTENDED_DESCR", length = 40, nullable = false)
    private String extendedDesCr;

    @Column(name = "PRODUCT_GROUP_NO", length = 4, nullable = false)
    private String productGroupNo;

    @Column(name = "EDP_NO", length = 26, nullable = false)
    private String edpNo;

    @Column(name = "EDP_NO_TYPE", length = 1, nullable = false)
    private String edpNoType;

    @Column(name = "UPC_NO", length = 18, nullable = false)
    private String upcNo;

    @Column(name = "ITEM_UOM", length = 2, nullable = false)
    private String itemUom;

    @Column(name = "ITEM_WEIGHT", precision = 7, scale = 2, nullable = false)
    private BigDecimal itemWeight;

    @Column(name = "CUBE_FEET", precision = 7, scale = 4, nullable = false)
    private BigDecimal cubeFeet;

    @Column(name = "BOM_ITEM_FLAG", length = 1, nullable = false)
    private String bomItemFlag;

    @Column(name = "DISPOSAL_FEE_FLAG", length = 1, nullable = false)
    private String disposalFeeFlag;

    @Column(name = "OBSOLETE_FLAG", length = 1, nullable = false)
    private String obsoleteFlag;

    @Column(name = "INTERCHANGEABLE", length = 1, nullable = false)
    private String interchangeable;

    @Column(name = "CASE_PACK_QTY", precision = 9, scale = 1, nullable = false)
    private BigDecimal casePackQty;

    @Column(name = "CASE_PACK_WEIGHT", precision = 8, nullable = false)
    private BigDecimal casePackWeight;

    @Column(name = "CASE_PACK_UOM", length = 2, nullable = false)
    private String casePackUom;

    @Column(name = "GROUP_SERIAL", length = 6, nullable = false)
    private String groupSerial;

    @Column(name = "COSTING_GROUP_NO", length = 3, nullable = false)
    private String costingGroupNo;

    @Column(name = "COSTING_SEQ_NO", nullable = false)
    private Integer costingSeqNo;

    @Column(name = "IC", precision = 12, scale = 3, nullable = false)
    private BigDecimal ic;

    @Column(name = "MICOST", precision = 12, scale = 3, nullable = false)
    private BigDecimal micost;

    @Column(name = "LIST_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal listPrice;

    @Column(name = "REAL_COST_CHG_DATE", nullable = false)
    private LocalDate realCostChgDate;

    @Column(name = "PRE_PRICE_IN", precision = 12, scale = 3, nullable = false)
    private BigDecimal prePriceIn;

    @Column(name = "PRE_IC", precision = 12, scale = 3, nullable = false)
    private BigDecimal preIc;

    @Column(name = "PRE_MICOST", precision = 12, scale = 3, nullable = false)
    private BigDecimal preMicost;

    @Column(name = "PRE_LIST_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal preListPrice;

    @Column(name = "PRE_COST_CHG_DATE", nullable = false)
    private LocalDate preCostChgDate;

    @Column(name = "ALT_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal altCost;

    @Column(name = "PRE_ALT_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal preAltCost;

    @Column(name = "ALT_AL09_FLAG", length = 1, nullable = false)
    private String altAl09Flag;

    @Column(name = "ALT_CA78_FLAG", length = 1, nullable = false)
    private String altCa78Flag;

    @Column(name = "ALT_MI91_FLAG", length = 1, nullable = false)
    private String altMi91Flag;

    @Column(name = "PRE_ALT_AL09_FLAG", length = 1, nullable = false)
    private String preAltAl09Flag;

    @Column(name = "PRE_ALT_CA78_FLAG", length = 1, nullable = false)
    private String preAltCa78Flag;

    @Column(name = "PRE_ALT_MI91_FLAG", length = 1, nullable = false)
    private String preAltMi91Flag;

    @Column(name = "TRANSFER_WEIGHT", precision = 8, scale = 2, nullable = false)
    private BigDecimal transferWeight;

    @Column(name = "TRANSFER_WT_UOM", length = 2, nullable = false)
    private String transferWtUom;

    @Column(name = "TRANSFER_MIN_QTY", precision = 9, nullable = false)
    private BigDecimal transferMinQty;

    @Column(name = "TRANSFER_UOM", length = 2, nullable = false)
    private String transferUom;

    @Column(name = "OLD_VENDOR_NO", length = 3, nullable = false)
    private String oldVendorNo;

    @Column(name = "BERRY_NO", length = 9, nullable = false)
    private String berryNo;

    @Column(name = "NEED_XREF", length = 1, nullable = false)
    private String needXref;

    @Column(name = "HAZARDOUS_FLAG", length = 1, nullable = false)
    private String hazardousFlag;

    @Column(name = "ITEM_STATUS", length = 1, nullable = false)
    private String itemStatus;

    @Column(name = "SUP_PRI_SEQ_NO", length = 1, nullable = false)
    private String supPriSeqNo;

    @Column(name = "CREATION_USERID", length = 8, nullable = false)
    private String creationUserId;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDateTime creationTmstmp;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private String lastUpdUserId;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDateTime lastUpdTmstmp;

    @Column(name = "CASE_REQUIRED_FLAG", length = 1, nullable = false)
    private String caseRequiredFlag;

    @Column(name = "COST_CODE", length = 1, nullable = false)
    private String costCode;

    @Column(name = "POP_CODE_CORP", length = 2, nullable = false)
    private String popCodeCorp;

    @Column(name = "SUPPLIER_RTN_FLAG", length = 1, nullable = false)
    private String supplierRtnFlag;

    @Column(name = "MATERIAL_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal materialCost;

    @Column(name = "LABOR_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal laborCost;

    @Column(name = "C_COSTING_GROUP_NO", length = 3, nullable = false)
    private String cCostingGroupNo;

    @Column(name = "C_COSTING_SEQ_NO", nullable = false)
    private Integer cCostingSeqNo;

    @Column(name = "C_IC", precision = 12, scale = 3, nullable = false)
    private BigDecimal cIc;

    @Column(name = "C_MICOST", precision = 12, scale = 3, nullable = false)
    private BigDecimal cMicost;

    @Column(name = "C_LIST_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal cListPrice;

    @Column(name = "C_REAL_COST_CHG_DA", nullable = false)
    private LocalDate cRealCostChgDa;

    @Column(name = "C_PRE_PRICE_IN", precision = 12, scale = 3, nullable = false)
    private BigDecimal cPrePriceIn;

    @Column(name = "C_PRE_IC", precision = 12, scale = 3, nullable = false)
    private BigDecimal cPreIc;

    @Column(name = "C_PRE_MICOST", precision = 12, scale = 3, nullable = false)
    private BigDecimal cPreMicost;

    @Column(name = "C_PRE_LIST_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal cPreListPrice;

    @Column(name = "C_PRE_COST_CHG_DA", nullable = false)
    private LocalDate cPreCostChgDa;

    @Column(name = "C_COST_CODE", length = 1, nullable = false)
    private String cCostCode;

    @Column(name = "C_POP_CODE_CORP", length = 2, nullable = false)
    private String cPopCodeCorp;

    @Column(name = "C_MATERIAL_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal cMaterialCost;

    @Column(name = "C_LABOR_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal cLaborCost;

    @Column(name = "C_TRANSFER_WEIGHT", precision = 8, scale = 2, nullable = false)
    private BigDecimal cTransferWeight;

    @Column(name = "C_TRANSFER_WT_UOM", length = 2, nullable = false)
    private String cTransferWtUom;

    @Column(name = "C_TRANSFER_MIN_QTY", precision = 9, nullable = false)
    private BigDecimal cTransferMinQty;

    @Column(name = "C_TRANSFER_UOM", length = 2, nullable = false)
    private String cTransferUom;

    @Column(name = "C_ITEM_UOM", length = 2, nullable = false)
    private String cItemUom;

    @Column(name = "C_ITEM_WEIGHT", precision = 7, scale = 2, nullable = false)
    private BigDecimal cItemWeight;

    @Column(name = "MRO_MFG_PART_NO", length = 40, nullable = false)
    private String mroMfgPartNo;

    @Column(name = "MRO_ITEM_NO", length = 40, nullable = false)
    private String mroItemNo;

    @Column(name = "MRO_UNSPSC", length = 8, nullable = false)
    private String mroUnspsc;

    @Column(name = "C_VND_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal cVndCost;

    @Column(name = "C_PRE_VND_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal cPreVndCost;

    @Column(name = "OIL_RECYCLE_CODE", length = 1, nullable = false)
    private String oilRecycleCode;

    @Column(name = "EXCLUDE_FROM_DISP", length = 1, nullable = false)
    private String excludeFromDisp;

    @Column(name = "M_COSTING_GROUP_NO", length = 3, nullable = false)
    private String mCostingGroupNo;

    @Column(name = "M_COSTING_SEQ_NO", nullable = false)
    private Integer mCostingSeqNo;

    @Column(name = "M_IC", precision = 13, scale = 3, nullable = false)
    private BigDecimal mIc;

    @Column(name = "M_MICOST", precision = 13, scale = 3, nullable = false)
    private BigDecimal mMicost;

    @Column(name = "M_LIST_PRICE", precision = 13, scale = 3, nullable = false)
    private BigDecimal mListPrice;

    @Column(name = "M_REAL_COST_CHG_DA", length = 10, nullable = false)
    private String mRealCostChgDa;

    @Column(name = "M_PRE_PRICE_IN", precision = 13, scale = 3, nullable = false)
    private BigDecimal mPrePriceIn;

    @Column(name = "M_PRE_IC", precision = 13, scale = 3, nullable = false)
    private BigDecimal mPreIc;

    @Column(name = "M_PRE_MICOST", precision = 13, scale = 3, nullable = false)
    private BigDecimal mPreMicost;

    @Column(name = "M_PRE_LIST_PRICE", precision = 13, scale = 3, nullable = false)
    private BigDecimal mPreListPrice;

    @Column(name = "M_PRE_COST_CHG_DA", length = 10, nullable = false)
    private String mPreCostChgDa;

    @Column(name = "M_COST_CODE", length = 1, nullable = false)
    private String mCostCode;

    @Column(name = "M_POP_CODE_CORP", length = 2, nullable = false)
    private String mPopCodeCorp;

    @Column(name = "M_MATERIAL_COST", precision = 13, scale = 3, nullable = false)
    private BigDecimal mMaterialCost;

    @Column(name = "M_LABOR_COST", precision = 13, scale = 3, nullable = false)
    private BigDecimal mLaborCost;

    @Column(name = "M_TRANSFER_WEIGHT", precision = 10, scale = 2, nullable = false)
    private BigDecimal mTransferWeight;

    @Column(name = "M_TRANSFER_WT_UOM", length = 2, nullable = false)
    private String mTransferWtUom;

    @Column(name = "M_TRANSFER_MIN_QTY", precision = 9, nullable = false)
    private BigDecimal mTransferMinQty;

    @Column(name = "M_TRANSFER_UOM", length = 2, nullable = false)
    private String mTransferUom;

    @Column(name = "M_ITEM_UOM", length = 2, nullable = false)
    private String mItemUom;

    @Column(name = "M_ITEM_WEIGHT", precision = 7, scale = 2, nullable = false)
    private BigDecimal mItemWeight;

    @Column(name = "M_VND_COST", precision = 13, scale = 3, nullable = false)
    private BigDecimal mVndCost;

    @Column(name = "M_PRE_VND_COST", precision = 13, scale = 3, nullable = false)
    private BigDecimal mPreVndCost;

    @Column(name = "M_REAL_COST_CHG_DATE", nullable = false)
    private LocalDate mRealCostChgDate;

    @Column(name = "M_PRE_COST_CHG_DATE", nullable = false)
    private LocalDate mPreCostChgDate;

    @Column(name = "PRE_OEM_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal preOemPrice;

    @Column(name = "OEM_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal oemPrice;

    @Column(name = "PRE_OEM_PRICE_CAN", precision = 12, scale = 3, nullable = false)
    private BigDecimal preOemPriceCan;

    @Column(name = "OEM_PRICE_CAN", precision = 12, scale = 3, nullable = false)
    private BigDecimal oemPriceCan;

    @Column(name = "PRE_OEM_PRICE_MEX", precision = 12, scale = 3, nullable = false)
    private BigDecimal preOemPriceMex;

    @Column(name = "OEM_PRICE_MEX", precision = 12, scale = 3, nullable = false)
    private BigDecimal oemPriceMex;

    @Column(name = "MTO_FLAG", length = 1, nullable = false)
    private String mtoFlag;

    @Column(name = "CORP_ABC_CLASS", length = 1, nullable = false)
    private String corpAbcClass;

    @Column(name = "MFG_PROD_GROUP", length = 30, nullable = false)
    private String mfgProdGroup;

    @Column(name = "NO_EXPORT", length = 1, nullable = false)
    private String noExport;

    @Column(name = "SUPPLIER_AVAILABILITY", length = 1, nullable = false)
    private String supplierAvailability;

    @Column(name = "LOW_COST_ITEM", length = 1, nullable = false)
    private String lowCostItem;

    @Column(name = "C_OBSOLETE_FLAG", length = 1, nullable = false)
    private String cObsoleteFlag;

    @Column(name = "FC_ITEM_IND", length = 1, nullable = false)
    private String fcItemInd;

    @Column(name = "SERIAL_NUMBER_FLAG", length = 1, nullable = false)
    private String serialNumberFlag;

    @Column(name = "SCHEDULE_ITEM", length = 1, nullable = false)
    private String scheduleItem;

    @Column(name = "PRODUCT_RATING", precision = 2, scale = 1, nullable = false)
    private BigDecimal productRating;

    @Column(name = "UNIT_WEIGHT_UOM", length = 2, nullable = false)
    private String unitWeightUom;

    @Column(name = "CUBIC_INCHES", precision = 15, scale = 4, nullable = false)
    private BigDecimal cubicInches;

    @Column(name = "PPIF_MFG_PROD_GROUP", length = 40, nullable = false)
    private String ppifMfgProdGroup;

    @Column(name = "GREEN_PRODUCT", length = 1, nullable = false)
    private String greenProduct;

    @Column(name = "OBSOLETE_EFF_DATE", nullable = false)
    private LocalDate obsoleteEffDate;

    @Column(name = "C_OBSOLETE_EFF_DATE", nullable = false)
    private LocalDate cObsoleteEffDate;

    @Column(name = "M_OBSOLETE_FLAG", length = 1, nullable = false)
    private String mObsoleteFlag;

    @Column(name = "M_OBSOLETE_EFF_DATE", nullable = false)
    private LocalDate mObsoleteEffDate;

    @Column(name = "ORDER_SUPP_CONN", length = 1, nullable = false)
    private String orderSuppConn;

    @Column(name = "EXCLUDE_PRICE_FROM_DISP", length = 1, nullable = false)
    private String excludePriceFromDisp;

    @Column(name = "EXCLUDE_INTCHG_FROM_DISP", length = 1, nullable = false)
    private String excludeIntchgFromDisp;

    @Column(name = "CPS_OVERRIDE", length = 8)
    private String cpsOverride;

    @Column(name = "HARMONIZED_TARIFF_CD", length = 12, nullable = false)
    private String harmonizedTariffCd;

    @Column(name = "ECCN", length = 7, nullable = false)
    private String eccn;

    @Column(name = "HAZARDOUS_EXCEPTION", length = 120, nullable = false)
    private String hazardousException;

    @Column(name = "PPIF_MFR_PRODUCT_GROUP_DESC", length = 40, nullable = false)
    private String ppifMfrProductGroupDesc;

    @Column(name = "PPIF_MINIMUM_ORDER_QTY", precision = 9, scale = 1, nullable = false)
    private BigDecimal ppifMinimumOrderQty;

    @Column(name = "PPIF_SPECIAL_PRICING", length = 1, nullable = false)
    private String ppifSpecialPricing;

    @Column(name = "PPIF_VALIDATE_DATE", nullable = false)
    private LocalDate ppifValidateDate;

    @Column(name = "SUGGESTED_REPLACE_MFR_PART_NO", length = 120, nullable = false)
    private String suggestedReplaceMfrPartNo;

    @Column(name = "SUGGESTED_REPLACE_MFR_CTL_NO", length = 5, nullable = false)
    private String suggestedReplaceMfrCtlNo;

}
