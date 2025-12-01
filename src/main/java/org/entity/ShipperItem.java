package org.entity;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="SHIPPER_ITEM")
@IdClass(ShipperItemId.class)

public class ShipperItem {
    @Id
    @Column(name = "MI_LOC", length = 4, nullable = false)
    private String miLoc;

    @Column(name = "SHIPPER_CTL_NO", length = 10, nullable = false)
    private String shipperCtlNo;

    @Column(name = "SHIPPER_LINE_NO", nullable = false)
    private Integer shipperLineNo;

    @Column(name = "ORDER_LINE_NO", nullable = false)
    private Integer orderLineNo;

    @Column(name = "ORDER_LINE_SUF", nullable = false)
    private Integer orderLineSuf;

    @Column(name = "CUST_PO_LINE_NO", length = 6, nullable = false)
    private String custPoLineNo;

    @Column(name = "COMP_ASSOC_FLAG", length = 1, nullable = false)
    private String compAssocFlag;

    @Column(name = "STK_NO_FLAG", length = 1, nullable = false)
    private String stkNoFlag;

    @Column(name = "SUPPLIER_NO", length = 3, nullable = false)
    private String supplierNo;

    @Column(name = "GROUP_SERIAL", length = 6, nullable = false)
    private String groupSerial;

    @Column(name = "MFG_PART_NO", length = 40, nullable = false)
    private String mfgPartNo;

    @Column(name = "PROD_GROUP_NO", length = 4, nullable = false)
    private String prodGroupNo;

    @Column(name = "QTY_ORDERED", precision = 9, scale = 1, nullable = false)
    private BigDecimal qtyOrdered;

    @Column(name = "QTY_SHIPPED", precision = 9, scale = 1, nullable = false)
    private BigDecimal qtyShipped;

    @Column(name = "QTY_BKORD", precision = 9, scale = 1, nullable = false)
    private BigDecimal qtyBkord;

    @Column(name = "QTY_BILLED", precision = 9, scale = 1, nullable = false)
    private BigDecimal qtyBilled;

    @Column(name = "UNIT_SELL_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal unitSellPrice;

    @Column(name = "HOW_PRICED_FLAG", length = 1, nullable = false)
    private String howPricedFlag;

    @Column(name = "SYSCON_BRANCH", length = 4, nullable = false)
    private String sysconBranch;

    @Column(name = "SYSCON_NUMBER", length = 8, nullable = false)
    private String sysconNumber;

    @Column(name = "PA_TYPE", length = 1, nullable = false)
    private String paType;

    @Column(name = "PRICE_OVERRIDE", length = 1, nullable = false)
    private String priceOverride;

    @Column(name = "UNIT_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal unitCost;

    @Column(name = "U_OF_M_CD", length = 1, nullable = false)
    private String uOfMCd;

    @Column(name = "MAN_COST_FLAG", length = 1, nullable = false)
    private String manCostFlag;

    @Column(name = "AFFECT_USAGE_FLAG", length = 1, nullable = false)
    private String affectUsageFlag;

    @Column(name = "DELETE_FLAG", length = 1, nullable = false)
    private String deleteFlag;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private String lastUpdUserId;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDateTime lastUpdTmstmp;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDateTime creationTmstmp;

    @Column(name = "PA_CALC_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal paCalcPrice;

    @Column(name = "SCRUNCH_PART_NO", length = 40, nullable = false)
    private String scrunchPartNo;

    @Column(name = "COST_AVAIL", length = 1, nullable = false)
    private String costAvail;

    @Column(name = "PROMSD_DELIV_DT", nullable = false)
    private LocalDate promsdDelivDt;

    @Column(name = "SUPPLIER", length = 5, nullable = false)
    private String supplier;

    @Column(name = "ITEM_NO", length = 8, nullable = false)
    private String itemNo;

    @Column(name = "ALLOCATED_QTY", precision = 9, scale = 1, nullable = false)
    private BigDecimal allocatedQty;

    @Column(name = "ORDER_LINE_NO_ALT", nullable = false)
    private Integer orderLineNoAlt;

    @Column(name = "ALLOCATE_FLAG", length = 1, nullable = false)
    private String allocateFlag;

    @Column(name = "ORIGINAL_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal originalCost;

    @Column(name = "CREATION_USERID", length = 8, nullable = false)
    private String creationUserId;

    @Column(name = "OLD_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal oldPrice;

    @Column(name = "COST_SOURCE", length = 2, nullable = false)
    private String costSource;

    @Column(name = "LAST_SOLD_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal lastSoldPrice;

    @Column(name = "INDEX_CARD_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal indexCardPrice;

    @Column(name = "STOREROOM_NO", length = 3, nullable = false)
    private String storeroomNo;

    @Column(name = "ITEM_STATUS", length = 2, nullable = false)
    private String itemStatus;

    @Column(name = "CHG_BACK_TYPE_CD", length = 2, nullable = false)
    private String chgBackTypeCd;

    @Column(name = "TAX_CODE", length = 1, nullable = false)
    private String taxCode;

    @Column(name = "SPECIAL_RATE", length = 2, nullable = false)
    private String specialRate;

    @Column(name = "TAX_AMT", precision = 13, scale = 4, nullable = false)
    private BigDecimal taxAmt;

    @Column(name = "PST_TAX", precision = 13, scale = 4, nullable = false)
    private BigDecimal pstTax;

    @Column(name = "GST_TAX", precision = 13, scale = 4, nullable = false)
    private BigDecimal gstTax;

    @Column(name = "TAX_PCT", precision = 6, scale = 4, nullable = false)
    private BigDecimal taxPct;

    @Column(name = "INBOUND_FRT", precision = 13, scale = 4, nullable = false)
    private BigDecimal inboundFrt;

    @Column(name = "OUTBOUND_FRT", precision = 13, scale = 4, nullable = false)
    private BigDecimal outboundFrt;

    @Column(name = "PRICE_COMP_FLAG", length = 1, nullable = false)
    private String priceCompFlag;

    @Column(name = "SYSCON_BRANCH_2", length = 4, nullable = false)
    private String sysconBranch2;

    @Column(name = "SYSCON_NO_2", length = 8, nullable = false)
    private String sysconNo2;

    @Column(name = "PA_TYPE_2", length = 1, nullable = false)
    private String paType2;

    @Column(name = "UNIT_SELL_PRICE_2", precision = 12, scale = 3, nullable = false)
    private BigDecimal unitSellPrice2;

    @Column(name = "SYSCON_BRANCH_3", length = 4, nullable = false)
    private String sysconBranch3;

    @Column(name = "SYSCON_NO_3", length = 8, nullable = false)
    private String sysconNo3;

    @Column(name = "PA_TYPE_3", length = 1, nullable = false)
    private String paType3;

    @Column(name = "UNIT_SELL_PRICE_3", precision = 12, scale = 3, nullable = false)
    private BigDecimal unitSellPrice3;

    @Column(name = "PRICE_OVERRIDE_REASON", length = 2, nullable = false)
    private String priceOverrideReason;

    @Column(name = "PRICE_OVERRIDE_USERID", length = 8, nullable = false)
    private String priceOverrideUserId;

    @Column(name = "OWNERSHIP", length = 1, nullable = false)
    private String ownership;

    @Column(name = "FINAL_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal finalCost;

    @Column(name = "CUSTOMER_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal customerCost;

    @Column(name = "PRICE_INCREASE", length = 1, nullable = false)
    private String priceIncrease;

    @Column(name = "STK_UOM", length = 2, nullable = false)
    private String stkUom;

    @Column(name = "SALES_UOM", length = 2, nullable = false)
    private String salesUom;

    @Column(name = "SALES_UOM_QTY", precision = 9, scale = 1, nullable = false)
    private BigDecimal salesUomQty;

    @Column(name = "SALES_CONV_FACTOR", precision = 6, scale = 4, nullable = false)
    private BigDecimal salesConvFactor;

    @Column(name = "SALES_UNIT_PRICE", precision = 13, scale = 4, nullable = false)
    private BigDecimal salesUnitPrice;

    @Column(name = "SALES_QTY_ORDERED", precision = 9, scale = 1, nullable = false)
    private BigDecimal salesQtyOrdered;

    @Column(name = "SALES_QTY_BKORD", precision = 9, scale = 1, nullable = false)
    private BigDecimal salesQtyBkord;

    @Column(name = "SALES_QTY_BILLED", precision = 9, scale = 1, nullable = false)
    private BigDecimal salesQtyBilled;

    @Column(name = "SALES_QTY_SHIPPED", precision = 9, scale = 1, nullable = false)
    private BigDecimal salesQtyShipped;

    @Column(name = "INCIDENTAL_QUALIFY", length = 1, nullable = false)
    private String incidentalQualify;

    @Column(name = "INCIDENTAL_PRICE", length = 1, nullable = false)
    private String incidentalPrice;

    @Column(name = "SKIP_LOCK_PRICING", length = 1, nullable = false)
    private String skipLockPricing;

    @Column(name = "SSS_CUST_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal sssCustCost;

    @Column(name = "SSS_WORK_ORDER_FLAG", length = 1, nullable = false)
    private String sssWorkOrderFlag;

    @Column(name = "FC_SOURCED", length = 1, nullable = false)
    private String fcSourced;

    @Column(name = "ADD_ON_ITEM", length = 1, nullable = false)
    private String addOnItem;

    @Column(name = "PROMOTION_NO", length = 8)
    private String promotionNo;

    @Column(name = "LOT_EXTENDED_COST", precision = 15, scale = 3, nullable = false)
    private BigDecimal lotExtendedCost;

    @Column(name = "ADD_ON_ITEM_NO", length = 8, nullable = false)
    private String addOnItemNo;

    @Column(name = "CUST_TAX_AMT", precision = 12, scale = 3, nullable = false)
    private BigDecimal custTaxAmt;

    @Column(name = "CUST_INBOUND_FRT", precision = 12, scale = 3, nullable = false)
    private BigDecimal custInboundFrt;

    @Column(name = "CUST_OUTBOUND_FRT", precision = 12, scale = 3, nullable = false)
    private BigDecimal custOutboundFrt;

    @Column(name = "CUSTOMER_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal customerPrice;

    @Column(name = "SALES_CUST_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal salesCustPrice;

    @Column(name = "CUST_UNIT_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal custUnitCost;

    @Column(name = "SSS_Z_CODE", length = 1, nullable = false)
    private String sssZCode;

    @Column(name = "ORIG_SHIPPER_LINE_NO", nullable = false)
    private Integer origShipperLineNo;

    @Column(name = "SHIP_CHARGES_CD", length = 2, nullable = false)
    private String shipChargesCd;

    @Column(name = "SHIP_METHOD_CD", length = 2, nullable = false)
    private String shipMethodCd;

    @Column(name = "CARRIER_CD", length = 4, nullable = false)
    private String carrierCd;

    @Column(name = "CARRIER_CONSIGNEE", length = 30, nullable = false)
    private String carrierConsignee;

    @Column(name = "FREIGHT_EXCEPTION_NO", nullable = false)
    private Integer freightExceptionNo;

    @Column(name = "CALCULATED_FRT", precision = 12, scale = 2, nullable = false)
    private BigDecimal calculatedFrt;

    @Column(name = "FRT_FACTOR", precision = 7, scale = 5, nullable = false)
    private BigDecimal frtFactor;

    @Column(name = "LIST_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal listPrice;

    @Column(name = "PA_PROD_GROUP_NO", length = 4, nullable = false)
    private String paProdGroupNo;

    @Column(name = "PA_SUPPLIER_NO", length = 5, nullable = false)
    private String paSupplierNo;

    @Column(name = "PA_ITEM_NO", length = 8, nullable = false)
    private String paItemNo;

    @Column(name = "API_CALCULATED_FRT", precision = 12, scale = 2, nullable = false)
    private BigDecimal apiCalculatedFrt;

    @Column(name = "API_FRT_FACTOR", precision = 9, scale = 4, nullable = false)
    private BigDecimal apiFrtFactor;

    @Column(name = "ORIGINAL_CALC_FREIGHT", precision = 12, scale = 2)
    private BigDecimal originalCalcFreight;

    @Column(name = "ORIGINAL_CALC_FREIGHT_SOURCE", length = 1)
    private String originalCalcFreightSource;

    @Column(name = "MAN_OUTBOUND_FRT_FLAG", length = 1, nullable = false)
    private String manOutboundFrtFlag;

    @Column(name = "FREIGHT_TIER", nullable = false)
    private Integer freightTier;

    @Column(name = "MAN_INBOUND_FRT_FLAG", length = 1, nullable = false)
    private String manInboundFrtFlag;

    @Column(name = "COST_FACTOR", precision = 7, scale = 4, nullable = false)
    private BigDecimal costFactor;

    @Column(name = "MFG_PROD_CODE", length = 30, nullable = false)
    private String mfgProdCode;

    @Column(name = "UNIT_COST_CURRENCY", length = 3, nullable = false)
    private String unitCostCurrency;

    @Column(name = "UNIT_COST_EXCHANGE_RATE", precision = 15, scale = 9, nullable = false)
    private BigDecimal unitCostExchangeRate;

    @Column(name = "UNIT_COST_EXCHANGE", precision = 12, scale = 3, nullable = false)
    private BigDecimal unitCostExchange;

    @Column(name = "BASE_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal baseCost;

    @Column(name = "TARIFF_FACTOR", precision = 7, scale = 4, nullable = false)
    private BigDecimal tariffFactor;

    @Column(name = "OUTLIER_ITEM_FLAG", length = 1, nullable = false)
    private String outlierItemFlag;



}
