package org.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.xml.validation.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "SHIPPER_COMPONENT")
@IdClass(ShipperComponentId.class)

public class ShipperComponent {
    @Id
    @Column(name = "MI_LOC", length = 4, nullable = false)
    private String miLoc;

    @Id
    @Column(name = "SHIPPER_CTL_NO", length = 10, nullable = false)
    private String shipperCtlNo;

    @Column(name = "SHIPPER_LINE_NO", nullable = false)
    private Integer shipperLineNo;

    @Column(name = "CMPNT_LINE_NO", nullable = false)
    private Integer cmpntLineNo;

    @Column(name = "SUPPLIER_NO", length = 3, nullable = false)
    private String supplierNo;

    @Column(name = "GROUP_SERIAL", length = 6, nullable = false)
    private String groupSerial;

    @Column(name = "MFG_PART_NO", length = 40, nullable = false)
    private String mfgPartNo;

    @Column(name = "CMPNT_QTY", precision = 9, scale = 1, nullable = false)
    private BigDecimal cmpntQty;

    @Column(name = "UNIT_SELL_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal unitSellPrice;

    @Column(name = "UNIT_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal unitCost;

    @Column(name = "U_OF_M_CD", length = 1, nullable = false)
    private String uOfMCd;

    @Column(name = "MAN_COST_FLAG", length = 1, nullable = false)
    private String manCostFlag;

    @Column(name = "DELETE_FLAG", length = 1, nullable = false)
    private String deleteFlag;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private String lastUpdUserId;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDateTime lastUpdTmstmp;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDateTime creationTmstmp;

    @Column(name = "CMPNT_LINE_SUF", nullable = false)
    private Integer cmpntLineSuf;

    @Column(name = "SUPPLIER", length = 5, nullable = false)
    private String supplier;

    @Column(name = "ITEM_NO", length = 8, nullable = false)
    private String itemNo;

    @Column(name = "ORDER_CTL_NO", length = 10, nullable = false)
    private String orderCtlNo;

    @Column(name = "ORDER_LINE_NO", nullable = false)
    private Integer orderLineNo;

    @Column(name = "ORDER_LINE_SUF", nullable = false)
    private Integer orderLineSuf;

    @Column(name = "ORD_CMPNT_LINE_NO", nullable = false)
    private Integer ordCmpntLineNo;

    @Column(name = "ORD_CMPNT_LINE_SUF", nullable = false)
    private Integer ordCmpntLineSuf;

    @Column(name = "ALLOCATED_QTY", precision = 9, scale = 1, nullable = false)
    private BigDecimal allocatedQty;

    @Column(name = "ALLOCATE_FLAG", length = 1, nullable = false)
    private String allocateFlag;

    @Column(name = "EXTENDED_DESCR", length = 40, nullable = false)
    private String extendedDescr;

    @Column(name = "SCRUNCH_PART_NO", length = 40, nullable = false)
    private String scrunchPartNo;

    @Column(name = "ORIGINAL_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal originalCost;

    @Column(name = "STOREROOM_NO", length = 3, nullable = false)
    private String storeroomNo;

    @Column(name = "OWNERSHIP", length = 1, nullable = false)
    private String ownership;

    @Column(name = "FINAL_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal finalCost;

    @Column(name = "CUSTOMER_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal customerCost;

    @Column(name = "CUST_STOCK_NO", length = 30, nullable = false)
    private String custStockNo;

    @Column(name = "SSS_CUST_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal sssCustCost;

    @Column(name = "COST_SOURCE", length = 2, nullable = false)
    private String costSource;

    @Column(name = "FC_SOURCED", length = 1, nullable = false)
    private String fcSourced;

    @Column(name = "HOW_PRICED_FLAG", length = 1, nullable = false)
    private String howPricedFlag;

    @Column(name = "SYSCON_BRANCH", length = 4, nullable = false)
    private String sysconBranch;

    @Column(name = "SYSCON_NO", length = 8, nullable = false)
    private String sysconNo;

    @Column(name = "PA_TYPE", length = 1, nullable = false)
    private String paType;

    @Column(name = "PRICE_OVERRIDE", length = 1, nullable = false)
    private String priceOverride;

    @Column(name = "PA_CALC_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal paCalcPrice;

    @Column(name = "LAST_SOLD_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal lastSoldPrice;

    @Column(name = "INDEX_CARD_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal indexCardPrice;

    @Column(name = "LIST_PRICE", precision = 12, scale = 3, nullable = false)
    private BigDecimal listPrice;

    @Column(name = "PA_PROD_GROUP_NO", length = 4, nullable = false)
    private String paProdGroupNo;

    @Column(name = "PA_SUPPLIER_NO", length = 5, nullable = false)
    private String paSupplierNo;

    @Column(name = "PA_ITEM_NO", length = 8, nullable = false)
    private String paItemNo;

    @Column(name = "INBOUND_FRT", precision = 14, scale = 4, nullable = false)
    private BigDecimal inboundFrt;

    @Column(name = "OUTBOUND_FRT", precision = 14, scale = 4, nullable = false)
    private BigDecimal outboundFrt;

    @Column(name = "CUST_INBOUND_FRT", precision = 12, scale = 3, nullable = false)
    private BigDecimal custInboundFrt;

    @Column(name = "CUST_OUTBOUND_FRT", precision = 12, scale = 3, nullable = false)
    private BigDecimal custOutboundFrt;

    @Column(name = "MAN_INBOUND_FRT_FLAG", length = 1, nullable = false)
    private String manInboundFrtFlag;

    @Column(name = "MAN_OUTBOUND_FRT_FLAG", length = 1, nullable = false)
    private String manOutboundFrtFlag;

    @Column(name = "FREIGHT_TIER", nullable = false)
    private Integer freightTier;

    @Column(name = "API_FRT_FACTOR", precision = 9, scale = 4, nullable = false)
    private BigDecimal apiFrtFactor;

    @Column(name = "ORIGINAL_CALC_FREIGHT", precision = 12, scale = 2, nullable = false)
    private BigDecimal originalCalcFreight;

    @Column(name = "ORIGINAL_CALC_FREIGHT_SOURCE", length = 1, nullable = false)
    private String originalCalcFreightSource;

    @Column(name = "FREIGHT_EXCEPTION_NO", nullable = false)
    private Integer freightExceptionNo;

    @Column(name = "CALCULATED_FRT", precision = 12, scale = 2, nullable = false)
    private BigDecimal calculatedFrt;

    @Column(name = "COST_FACTOR", precision = 7, scale = 4, nullable = false)
    private BigDecimal costFactor;

    @Column(name = "MFG_PROD_CODE", length = 30, nullable = false)
    private String mfgProdCode;

    @Column(name = "BASE_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal baseCost;

    @Column(name = "TARIFF_FACTOR", precision = 7, scale = 4, nullable = false)
    private BigDecimal tariffFactor;



}
