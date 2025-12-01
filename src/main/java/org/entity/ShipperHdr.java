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
@Table(name="SHIPPER_HDR")
@IdClass(ShipperHdrId.class)
//Entity class for BROP.SHIPPER_HDR
public class ShipperHdr {

    @Id
    @Column(name = "MI_LOC", length = 4, nullable = false)
    private String miLoc;

    @Column(name = "SHIPPER_CTL_NO", length = 10, nullable = false)
    private String shipperCTLNo;

    @Column(name = "ORDER_CTL_NO",length = 10,nullable = false)
    private String orderCTLNo;

    @Column(name = "SHIP_TO_CUST_NO",length = 8,nullable = false)
    private String shipToCustNo;

    @Column(name = "BILL_TO_CUST_NO",length = 8,nullable = false)
    private String billToCustNo;

    @Column(name = "TAX_CODE",length = 3,nullable = false)
    private String taxCode;

    @Column(name = "SHIP_TO_OVERRIDE",length = 1,nullable = false)
    private String shipToOverride;

    @Column(name = "CUST_PO_NO",length = 22,nullable = false)
    private String custPoNo;

    @Column(name = "CUST_RELEASE_NO",length = 30,nullable = false)
    private String custReleaseNo;

    @Column(name = "CUST_RFQ_NO",length = 45,nullable = false)
    private String custRfqNo;

    @Column(name = "HANDLING_INST",length = 55,nullable = false)
    private String handlingInst;

    @Column(name = "ORDER_SOURCE_CD",length = 2,nullable = false)
    private String orderSourceCd;

    @Column(name = "SHIP_CHARGES_CD",length = 2,nullable = false)
    private String shipChargesCd;

    @Column(name = "SHIP_METHOD_CD",length = 2,nullable = false)
    private String shipMethodCd;


    @Column(name = "CARRIER_CD",length = 4,nullable = false)
    private String carrierCd;

    @Column(name = "INVOICE_TYPE_CD", length = 2, nullable = false)
    private String invoiceTypeCd;


    @Column(name = "CUST_CREDIT_CD", length = 2, nullable = false)
    private String custCreditCd;


    @Column(name = "ORIG_INV_NO", length = 10, nullable = false)
    private String origInvNo;


    @Column(name = "RESTOCK_CHARGE", precision = 12, scale = 2, nullable = false)
    private BigDecimal restockCharge;


    @Column(name = "RESTOCK_FRT", precision = 12, scale = 2, nullable = false)
    private BigDecimal restockFrt;


    @Column(name = "SUPPLIER_INV_NO",length = 15,nullable = false)
    private String supplierInvNo;


    @Column(name = "TAX_OUTBND_FRT", length = 1, nullable = false)
    private String taxOutbndFrt;


    @Column(name = "MDSE_SHIPPED_PRICE", precision = 12, scale = 2, nullable = false)
    private String mdseShippedPrice;


    @Column(name = "MDSE_SHIPPED_COST", precision = 12, scale = 2, nullable = false)
    private String mdseShippedCost;


    @Column(name = "SALES_TAX_PCT", precision = 6, scale = 4, nullable = false)
    private String salesTaxPct;

    @Column(name = "SALES_TAX_AMT", precision = 12, scale = 2, nullable = false)
    private String salesTaxAmt;

    @Column(name = "SALES_TAX_TOTAL", precision = 12, scale = 2, nullable = false)
    private String salesTaxTotal;

    @Column(name = "INBOUND_FRT", precision = 12, scale = 2, nullable = false)
    private String inboundFrt;

    @Column(name = "OUTBOUND_FRT", precision = 12, scale = 2, nullable = false)
    private String outboundFrt;

    @Column(name = "TOTAL_FRT", precision = 12, scale = 2, nullable = false)
    private String totalFrt;

    @Column(name = "OTHER_CHARGES", precision = 12, scale = 2, nullable = false)
    private String otherCharges;

    @Column(name = "TOTAL_SHIP_AMT", precision = 12, scale = 2, nullable = false)
    private String totalShipAmt;

    @Column(name = "DISCOUNT_AMT", precision = 12, scale = 2, nullable = false)
    private String discountAmt;

    @Column(name = "DISCOUNT_DATE", nullable = false)
    private LocalDate discountDate;

    @Column(name = "LINES_SHIPPED", nullable = false)
    private int linesShipped;

    @Column(name = "LINES_W_COMPNTS" ,nullable = false)
    private String linesWComPnTs;

    @Column(name = "COMPNT_LINES",nullable = false)
    private String comPnTLines;

    @Column(name = "COMMENT_LINES",nullable = false)
    private String commentLines;

    @Column(name = "ENTERED_BY_ID", length = 8, nullable = false)
    private String enteredById;

    @Column(name = "TAKEN_BY", length = 2, nullable = false)
    private String takenBy;

    @Column(name = "ORDER_DATE",nullable = false)
    private LocalDate orderDate;

    @Column(name = "DUE_DATE", nullable = false)
    private LocalDate dueDate;

    @Column(name = "SHIP_DATE", nullable = false)
    private LocalDate shipDate;

    @Column(name = "AR_POSTED_FLAG", length = 1, nullable = false)
    private String arPostedFlag;

    @Column(name = "INV_POSTED_FLAG", length = 1, nullable = false)
    private String invPostedFlag;

    @Column(name = "TRANSMIT_FLAG", length = 1, nullable = false)
    private String transmitFlag;

    @Column(name = "PRICE_SHIPPER", length = 1, nullable = false)
    private String priceShipper;

    @Column(name = "SUMMARY_BILL_NO", length = 10, nullable = false)
    private String summaryBillNo;

    @Column(name = "SUMMARY_BILL_FMT", length = 2, nullable = false)
    private String summaryBillFmt;

    @Column(name = "DELETE_FLAG", length = 1, nullable = false)
    private String deleteFlag;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private String lastUpdUserid;

    @Column(name = "LAST_UPD_TERMID", length = 4, nullable = false)
    private String lastUpdTermId;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDateTime lastUpdTmsTmp;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDateTime creationTmsTmp;


    @Column(name = "AMEX_POST_DATE", length = 5, nullable = false)
    private String amexPostDate;

    @Column(name = "PROJECT_DIST_CD", length = 17, nullable = false)
    private String projectDistCd;


    @Column(name = "AMEX_AUTH_CD", length = 6, nullable = false)
    private String amexAuthCd;


    @Column(name = "GEO_CODE", length = 9, nullable = false)
    private String geoCode;

    @Column(name = "TAX_EXEMPT_FLAG", length = 1, nullable = false)
    private String taxExemptFlag;

    @Column(name = "SPECIAL_TAX_CD", length = 2, nullable = false)
    private String specialTaxCd;

    @Column(name = "TAX_OVERRIDE_TYPE", length = 1, nullable = false)
    private String taxOverrideType;

    @Column(name = "SALESMAN_ID", length = 2, nullable = false)
    private String salesmanId;

    @Column(name = "AR_POSTED_DATE", nullable = false)
    private LocalDate arPostedDate;

    @Column(name = "CONSIGN_INV_FLAG", length = 1, nullable = false)
    private String consignInvFlag;

    @Column(name = "TOTAL_VAS", precision = 12, scale = 2, nullable = false)
    private BigDecimal totalVas;

    @Column(name = "SHIP_COMPLETE", length = 1, nullable = false)
    private String shipComplete;

    @Column(name = "SALES_POSTED_DATE", nullable = false)
    private LocalDate salesPostedDate;

    @Column(name = "PST_TAX", precision = 12, scale = 2, nullable = false)
    private BigDecimal pstTax;

    @Column(name = "GST_TAX", precision = 12, scale = 2, nullable = false)
    private BigDecimal gstTax;

    @Column(name = "ORDER_EXCHANGE", precision = 15, scale = 9, nullable = false)
    private BigDecimal orderExchange;

    @Column(name = "SHIPPER_EXCHANGE", precision = 15, scale = 9, nullable = false)
    private BigDecimal shipperExchange;

    @Column(name = "SERVICE_TYPE", length = 1, nullable = false)
    private String serviceType;

    @Column(name = "COD_FLAG", length = 1, nullable = false)
    private String codFlag;

    @Column(name = "CREATION_USERID", length = 8, nullable = false)
    private String creationUserId;

    @Column(name = "PRICE_GUIDE", length = 1, nullable = false)
    private String priceGuide;

    @Column(name = "STOREROOM_NO", length = 3, nullable = false)
    private String storeroomNo;

    @Column(name = "CC_BILLING_NO", length = 8, nullable = false)
    private String ccBillingNo;

    @Column(name = "REBILL_INVOICE", length = 1, nullable = false)
    private String rebillInvoice;

    @Column(name = "LOCK_FRT_CHARGE", length = 1, nullable = false)
    private String lockFrtCharge;

    @Column(name = "MDSE_SHIPPED_FIN_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal mdseShippedFinCost;

    @Column(name = "MDSE_SHIPPED_CUST_COST", precision = 12, scale = 3, nullable = false)
    private BigDecimal mdseShippedCustCost;

    @Column(name = "CREATION_APPLICATION", length = 2, nullable = false)
    private String creationApplication;

    @Column(name = "DIRECT_SHIP_BILLING", length = 1, nullable = false)
    private String directShipBilling;

    @Column(name = "FILLED_FROM_RECEIPT", length = 1, nullable = false)
    private String filledFromReceipt;

    @Column(name = "DIRECT_SHIP_BILL_LOC", length = 4, nullable = false)
    private String directShipBillLoc;

    @Column(name = "RESTOCK_PERCENT", precision = 8, scale = 2, nullable = false)
    private BigDecimal restockPercent;

    @Column(name = "PICKING_INVOICE_IND", length = 1, nullable = false)
    private String pickingInvoiceInd;

    @Column(name = "ITEM_AUTO_COST_CHG_IND", length = 1, nullable = false)
    private String itemAutoCostChgInd;

    @Column(name = "EXCEL_UPLOAD_IND", length = 1, nullable = false)
    private String excelUploadInd;

    @Column(name = "CC_ACCT_OVERRIDE", length = 1, nullable = false)
    private String ccAcctOverride;

    @Column(name = "LOT_EXTENDED_COST", precision = 15, scale = 3, nullable = false)
    private BigDecimal lotExtendedCost;

    @Column(name = "GOV_CERT_ID", length = 64, nullable = false)
    private String govCertId;

    @Column(name = "GOV_CNF_NO", length = 5, nullable = false)
    private String govCnfNo;

    @Column(name = "COMMERCIAL_CURRENCY", length = 3, nullable = false)
    private String commercialCurrency;

    @Column(name = "CURRENCY_TYPE", length = 1, nullable = false)
    private String currencyType;

    @Column(name = "CUSTOMER_PRICE", precision = 12, scale = 2, nullable = false)
    private BigDecimal customerPrice;

    @Column(name = "CUST_MDSE_SHIPPED_PRICE", precision = 12, scale = 2, nullable = false)
    private BigDecimal custMdseShippedPrice;

    @Column(name = "CUST_SALES_TAX_AMT", precision = 12, scale = 2, nullable = false)
    private BigDecimal custSalesTaxAmt;

    @Column(name = "CUST_SALES_TAX_TOTAL", precision = 12, scale = 2, nullable = false)
    private BigDecimal custSalesTaxTotal;

    @Column(name = "CUST_INBOUND_FRT", precision = 12, scale = 2, nullable = false)
    private BigDecimal custInboundFrt;

    @Column(name = "CUST_OUTBOUND_FRT", precision = 12, scale = 2, nullable = false)
    private BigDecimal custOutboundFrt;

    @Column(name = "CUST_TOTAL_FRT", precision = 12, scale = 2, nullable = false)
    private BigDecimal custTotalFrt;

    @Column(name = "CUST_OTHER_CHARGES", precision = 12, scale = 2, nullable = false)
    private BigDecimal custOtherCharges;

    @Column(name = "FUNCTIONAL_EXCHANGE", precision = 15, scale = 9, nullable = false)
    private BigDecimal functionalExchange;

    @Column(name = "CUST_RESTOCK_CHARGE", precision = 12, scale = 2, nullable = false)
    private BigDecimal custRestockCharge;

    @Column(name = "CUST_RESTOCK_FRT", precision = 12, scale = 2, nullable = false)
    private BigDecimal custRestockFrt;

    @Column(name = "GOV_CERT_UPD_TMSTMP")
    private LocalDateTime govCertUpdTmstmp;

    @Column(name = "CASH_SALES_ROUNDING_TOTAL", precision = 2, scale = 2, nullable = false)
    private BigDecimal cashSalesRoundingTotal;

    @Column(name = "PRICE_OVERRIDE_REASON", length = 2, nullable = false)
    private String priceOverrideReason;

    @Column(name = "PRICE_OVERRIDE_USERID", length = 8, nullable = false)
    private String priceOverrideUserId;

    @Column(name = "FREIGHT_LOCKED_FLAG", length = 1, nullable = false)
    private String freightLockedFlag;

    @Column(name = "FREIGHT_REASON_CD", length = 2)
    private String freightReasonCd;

    @Column(name = "CARRIER_CONSIGNEE", length = 30, nullable = false)
    private String carrierConsignee;

    @Column(name = "CALCULATED_FRT_TOTAL", precision = 12, scale = 2, nullable = false)
    private BigDecimal calculatedFrtTotal;

    @Column(name = "API_CALCULATED_FRT_TOTAL", precision = 12, scale = 2, nullable = false)
    private BigDecimal apiCalculatedFrtTotal;

    @Column(name = "TOTAL_CALCULATED_FRT", precision = 12, scale = 2, nullable = false)
    private BigDecimal totalCalculatedFrt;

    @Column(name = "FREIGHT_TIER", nullable = false)
    private Integer freightTier;

    @Column(name = "HAS_TRACKING", length = 1, nullable = false)
    private String hasTracking;

    @Column(name = "ORIGINAL_CALC_FREIGHT_TOTAL", precision = 12, scale = 2, nullable = false)
    private BigDecimal originalCalcFreightTotal;

    @Column(name = "MAN_OUTBOUND_FRT_FLAG", length = 1, nullable = false)
    private String manOutboundFrtFlag;

    @Column(name = "MAN_INBOUND_FRT_FLAG", length = 1, nullable = false)
    private String manInboundFrtFlag;


}
