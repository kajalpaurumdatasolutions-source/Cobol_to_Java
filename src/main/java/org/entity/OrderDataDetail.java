package org.entity;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ORDER_DATA_DETAIL")
@IdClass(OrderDataDetailId.class)
public class OrderDataDetail {
    @Id
    @Column(name = "HEADER_ID", nullable = false)
    private int headerId;

    @Column(name = "DETAIL_SEQ", nullable = false)
    private int detailSeq;

    @Column(name = "PLAN_ID", nullable = false)
    private int planId;

    @Column(name = "PLAN_PRODUCT_PROD_TYPE", length = 10, nullable = false)
    private String planProductProdType;

    @Column(name = "PLAN_PRODUCT_PROD_ID", length = 30, nullable = false)
    private String planProductProdId;

    @Column(name = "CUSTOMER_NO", length = 45, nullable = false)
    private String customerNo;

    @Column(name = "PLAN_SUPPLIER_AP_VENDOR_NO", length = 9, nullable = false)
    private String planSupplierApVendorNo;

    @Column(name = "PLAN_SUPPLIER_MFR_CTL_NO", length = 5, nullable = false)
    private String planSupplierMfrCTLNo;

    @Column(name = "PLAN_PRODUCT_DESC", length = 100, nullable = false)
    private String planProductDesc;

    @Column(name = "PLAN_PRODUCT_CALC_TYPE", length = 1, nullable = false)
    private String planProductCalcType;

    @Column(name = "PLAN_PRODUCT_CALC_VALUE ", precision = 12, scale = 3, nullable = false)
    private BigDecimal planProductCalcValue;

    @Column(name = "ORDER_DETAIL_DESC", length = 45, nullable = false)
    private String orderDetailDesc;

    @Column(name = "STARTING_COST ", precision = 12, scale = 3, nullable = false)
    private BigDecimal startingCost;

    @Column(name = "REBATE_AMOUNT ", precision = 12, scale = 3, nullable = false)
    private BigDecimal rebateAmount;

    @Column(name = "ENDING_COST ", precision = 12, scale = 3, nullable = false)
    private BigDecimal endingCost;

    @Column(name = "IGNORED", length = 1, nullable = false)
    private String ignored;

    @Column(name = "INVOICE_CTL_NO", length = 8, nullable = false)
    private String invoiceCTLNo;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDateTime creationTmsTmp;

    @Column(name = "CREATION_USERID", length = 8, nullable = false)
    private String creationUserid;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDateTime lastUpdTmsTmp;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private String lastUpdUserid;

    @Column(name = "PLAN_DESC", length = 45, nullable = false)
    private String planDesc;

    @Column(name = "QUOTE_NUMBER", length = 45, nullable = false)
    private String quoteNumber;

    @Column(name = "PLAN_STATUS", length = 10, nullable = false)
    private String planStatus;

    @Column(name = "START_DATE", nullable = false)
    private LocalDate startDate;

    @Column(name = "END_DATE", nullable = false)
    private LocalDate endDate;

    @Column(name = "PLAN_CORP", length = 1, nullable = false)
    private String planCorp;

    @Column(name = "PLAN_SCOPE", length = 10, nullable = false)
    private String planScope;

    @Column(name = "USE_HISTORICAL_COST", length = 1, nullable = false)
    private String useHistoricalCost;

    @Column(name = "USE_DEVIATED_COST", length = 1, nullable = false)
    private String useDeviatedCost;

    @Column(name = "PLAN_TYPE_ID", nullable = false)
    private Integer planTypeId;

    @Column(name = "SALESMAN_COMPENSATED", length = 1, nullable = false)
    private String salesmanCompensated;

    @Column(name = "LOCK_COST", length = 1, nullable = false)
    private String lockCost;

    @Column(name = "REBATE_STATUS", length = 2, nullable = false)
    private String rebateStatus;

    @Column(name = "REBATE_PROCESSDATE", nullable = false)
    private LocalDate rebateProcessDate;

    @Column(name = "REASON_CODE", length = 2, nullable = false)
    private String reasonCode;

    @Column(name = "AP_INVOICE_NO", length = 8, nullable = false)
    private String apInvoiceNo;

    @Column(name = "CORRECTED_AMT", precision = 12, scale = 6, nullable = false)
    private BigDecimal correctedAmt;

    @Column(name = "REJECT_AMT", precision = 12, scale = 6, nullable = false)
    private BigDecimal rejectAmt;

    @Column(name = "ACTUAL_AMT", precision = 12, scale = 6, nullable = false)
    private BigDecimal actualAmt;

    @Column(name = "REJECT_CODE", length = 2, nullable = false)
    private String rejectCode;

    @Column(name = "REJECT_USER", length = 8, nullable = false)
    private String rejectUser;

    @Column(name = "EDP_NO", length = 26, nullable = false)
    private String edpNo;

    @Column(name = "UPC_NO", length = 18, nullable = false)
    private String upcNo;

    @Column(name = "REJECT_REBATE_PROCESSDATE", nullable = false)
    private LocalDate rejectRebateProcessDate;

    @Column(name = "REJECT_AP_INVOICE_NO", length = 8, nullable = false)
    private String rejectApInvoiceNo;

    @Column(name = "MATCHED_PURCH_CTL_NO", length = 8, nullable = false)
    private String matchedPurchCtlNo;

    @Column(name = "NATL_ACCT", length = 10, nullable = false)
    private String natlAcct;

    @Column(name = "IMPORT_FILE", length = 500, nullable = false)
    private String importFile;

    @Column(name = "SUP_CREDIT_NO", length = 12, nullable = false)
    private String supCreditNo;

    @Column(name = "PLAN_PRODUCT_S_CALC_TYPE", length = 1, nullable = false)
    private String planProductSCalcType;

    @Column(name = "PLAN_PRODUCT_S_CALC_VALUE", precision = 12, scale = 3, nullable = false)
    private BigDecimal planProductSCalcValue;

    @Column(name = "SHARED_REBATE_AMOUNT", precision = 12, scale = 3, nullable = false)
    private BigDecimal sharedRebateAmount;

    @Column(name = "RETAINED_REBATE_AMOUNT", precision = 12, scale = 3, nullable = false)
    private BigDecimal retainedRebateAmount;

    @Column(name = "SSS_Z_CODE", length = 1, nullable = false)
    private String sssZCode;

    @Column(name = "ITEM_NO", length = 8, nullable = false)
    private String itemNo;

}
