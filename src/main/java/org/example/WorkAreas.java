package org.example;
import lombok.Getter;
import lombok.Setter;
import lombok.Data;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
public class WorkAreas {

    //Work Areas
    private String pgm = "SS4000";                                              //Work Areas PGM
    private int textLength = 120;                                               //TEXT-LENGTH
    public static class SqlCodeMessage {                                        //SQLCODE-MESSAGE
        @Getter @Setter
        private int msgLength = 960;                                            //MSG-LENGTH
        @Getter @Setter
        private List<String> msgText = new ArrayList<>(List.of(new String[8])); //MSG-TEXT
        @Getter @Setter
        private String msgLocation = "";                                        //MSG-LOCATION
    }
    private SqlCodeMessage sqlCodeMessage = new SqlCodeMessage();

    private String wsDate = "";                                                 //WS-DATE
    private String wsTime = "";                                                 //WS-TIME
    private int lsub = 0;                                                       //LSUB
    private int wsKeyId = 0;                                                    //WS-KEY-ID

    private BigDecimal wsMiCost = BigDecimal.ZERO;                              //WS-MICOST
    private BigDecimal ws1Pct = BigDecimal.ZERO;                                //WS-1PCT
    private BigDecimal wsRebateAmountPpb = BigDecimal.ZERO;                     //WS-REBATE-AMOUNT-PPB
    private BigDecimal wsRebateAmount = BigDecimal.ZERO;                        //WS-REBATE-AMOUNT
    private BigDecimal wsRebateAmount1Pct = BigDecimal.ZERO;                    //WS-REBATE-AMOUNT-1PCT
    private BigDecimal wsAfterRebateCost = BigDecimal.ZERO;                     // WS-AFTER-REBATE-COST
    private BigDecimal wsAfterRebateCost1Pct = BigDecimal.ZERO;                 //WS-AFTER-REBATE-COST-1PCT
    private BigDecimal wsCustomerCost = BigDecimal.ZERO;                        //WS-CUSTOMER-COST
    private BigDecimal wsAllCusTCost = BigDecimal.ZERO;                         //WS-ALL-CUST-COST
    private BigDecimal wsNetCustomerCost = BigDecimal.ZERO;                     //WS-NET-CUSTOMER-COST
    private BigDecimal wsCost = BigDecimal.ZERO;                                //WS-COST
    private BigDecimal wsCost1Pct = BigDecimal.ZERO;                            //WS-COST-1PCT
    private BigDecimal wsInqFinalCost = BigDecimal.ZERO;                        //WS-INQ-FINAL-COST
    private BigDecimal ws1PctDiff = BigDecimal.ZERO;                            //WS-1PCT-DIFF
    private BigDecimal wsInitialCost = BigDecimal.ZERO;                         //WS-INITIAL-COST
    private BigDecimal wsInitialCost1Pct = BigDecimal.ZERO;                     //WS-INITIAL-COST-1PCT
    private BigDecimal wsNetInitialCost = BigDecimal.ZERO;                      //WS-NET-INITIAL-COST
    private BigDecimal wsNetInitialCost1Pct = BigDecimal.ZERO;                  //WS-NET-INITIAL-COST-1PCT
    private BigDecimal wsHoldInitCost = BigDecimal.ZERO;                        //WS-HOLD-INIT-COST
    private BigDecimal wsNetCalcCost = BigDecimal.ZERO;                         //WS-NET-CALC-COST
    private BigDecimal wsNetCalcRebate = BigDecimal.ZERO;                       //WS-NET-CALC-REBATE
    private BigDecimal wsAdjRebate = BigDecimal.ZERO;                           //WS-ADJ-REBATE
    private BigDecimal wsCostCheck = BigDecimal.ZERO;                           //WS-COST-CHECK
    private BigDecimal wsOrderQty = BigDecimal.ZERO;                            //WS-ORDER-QTY
    private BigDecimal wsAbsMiCost = BigDecimal.ZERO;                           //WS-ABS-MICOST
    private BigDecimal wsAbsOrigItemCost = BigDecimal.ZERO;                     //WS-ABS-ORIG-ITEM-COST
    private BigDecimal wsAbsCost = BigDecimal.ZERO;                             //WS-ABS-COST
    private BigDecimal wsAbsNetValue = BigDecimal.ZERO;                         //WS-ABS-NET-VALUE

    private String wsPrevCalcType = "";                                         //WS-PREV-CALC-TYPE
    private String wsPlanDesc = "";                                             //WS-PLAN-DESC
    private String wsLandedCostFactor = "";                                     //WS-LANDED-COST-FACTOR
    private BigDecimal wsLandedCostFactorN = BigDecimal.ZERO;                   //WS-LANDED-COST-FACTOR-N

    private int wsSub = 0;                                                      //WS-SUB
    private int wsMaxSub = 0;                                                   //WS-MAX-SUB
    private String wsPlanTypeCd = "";                                           //WS-PLAN-TYPE-CD

    public static class CalcTypeEntry {
        @Getter  @Setter
        private String wsCalcType = "";                                         //WS-CALC-TYPE
        @Getter  @Setter
        private int wsPlanTypeId = 0;                                           //WS-PLAN-TYPE-ID
        @Getter  @Setter
        private String wsPlanScope = "";                                        //WS-PLAN-SCOPE
        @Getter  @Setter
        private BigDecimal wsRebate = BigDecimal.ZERO;                          //WS-REBATE
    }
    private List<String> wsCalcTypeList = new ArrayList<>(List.of(new String[5]));       //WS-CALC-TYPE-LIST OCCURS 5 TIMES

    //DB Host Variables
    private String currentTmSTmp="0";                                           //DB-CURRENT-TMSTMP
    private String woTmSTmp="0";                                                //DB-WO-TMSTMP
    private String woCheck="";                                                  //DB-WO-CHECK
    private String paType = " ";                                                //DB-PA-TYPE
    private int planId = 0;                                                     //DB-PLAN-ID
    private int mfrPlanId = 0;                                                  //DB-MFR-PLAN-ID
    private String mfrPlanIdX = "";                                             //WS-MFR-PLAN-ID-X
    private int wsMfrPlanId = 0;                                                //WS-MFR-PLAN-ID
    private String includeFlag = " ";                                           //DB-INCLUDE-FLAG
    private String planProdInclude = " ";                                       //DB-PLAN-PROD-INCLUDE
    private String profilePlanDesc = "";                                        //DB-PROFILE-PLAN-DESC
    private String quoteNumber = "";                                            //DB-QUOTE-NUMBER
    private String planStatus = "";                                             //DB-PLAN-STATUS
    private String defaultStatus = "";                                          //DB-DEFAULT-STATUS
    private String costSource = "";                                             //DB-COST-SOURCE
    private String creationTmSTmp = "";                                         //DB-CREATION-TMSTMP
    private String startDate = "";                                              //DB-START-DATE
    private String endDate = "";                                                //DB-END-DATE
    private String psStartDate = "";                                            //DB-PS-START-DATE
    private String psEndDate = "";                                              //DB-PS-END-DATE
    private String loadDate = "";                                               //DB-LOAD-DATE
    private String useActualVendCost = " ";                                     //DB-USE-ACTUAL-VEND-COST
    private BigDecimal historyCost = BigDecimal.ZERO;                           //DB-HISTORY-COST
    private BigDecimal usCost = BigDecimal.ZERO;                                //DB-US-COST
    private BigDecimal canCost = BigDecimal.ZERO;                               //DB-CAN-COST
    private String orderDate = "";                                              //DB-ORDER-DATE
    private String origInvNo = "";                                              //DB-ORIG-INV-NO
    private BigDecimal origInvQty = BigDecimal.ZERO;                            //DB-ORIG-INV-QTY
    private String planDesc = "";                                               //DB-PLAN-DESC
    private String planCorp = " ";                                              //DB-PLAN-CORP
    private String planScope = "";                                              //DB-PLAN-SCOPE
    private String useHistorical = " ";                                         //DB-USE-HISTORICAL
    private String useDeviated = " ";                                           //DB-USE-DEVIATED
    private String salesmanCompensated = " ";                                   // DB-SALESMAN-COMPENSATED
    private String lockCost = " ";                                              //DB-LOCK-COST
    private String spotBuyCheck = " ";                                          //DB-SPOT-BUY-CHECK
    private String deviatedPricing = " ";                                       //DB-DEVIATED-PRICING
    private int planTypeId = 0;                                                 //DB-PLAN-TYPE-ID
    private String sortSeq = "";                                                //DB-SORT-SEQ
    private String sortSubSeq = "";                                             //DB-SORT-SUB-SEQ
    private String calcType = " ";                                              //DB-CALC-TYPE

    private String globalExceptions = " ";                                      //DB-GLOBAL-EXCEPTIONS
    private String planIncludeMto = " ";                                        //DB-PLAN-INCLUDE-MTO
    private String itemIncludeMto = " ";                                        //DB-ITEM-INCLUDE-MTO
    private String sssZCode = " ";                                              //DB-SSS-Z-CODE
    private String landedCostCorpExclude = " ";                                 //DB-LANDED-COST-CORP-EXCLUDE
    private BigDecimal landedCostFactor = BigDecimal.ZERO;                      //DB-LANDED-COST-FACTOR
    private BigDecimal landedCostDec = BigDecimal.ZERO;                         //DB-LANDED-COST-DEC
    private String tariffCorpExclude = " ";                                     //DB-TARIFF-CORP-EXCLUDE
    private BigDecimal tariffFactor = BigDecimal.ZERO;                          //DB-TARIFF-FACTOR
    private BigDecimal tariffDec = BigDecimal.ZERO;                             //DB-TARIFF-DEC
    private BigDecimal lcfCan = BigDecimal.ZERO;                                //DB-LCF-CAN
    private BigDecimal lcfCanDec = BigDecimal.ZERO;                             //DB-LCF-CAN-DEC
    private BigDecimal costFactor = BigDecimal.ZERO;                            //DB-COST-FACTOR
    private BigDecimal costFactorDec = BigDecimal.ZERO;                         //DB-COST-FACTOR-DEC
    private String crCostSource = "";                                           //CR-COST-SOURCE
    private String crFcCostSource = "";                                         //CR-FC-COST-SOURCE
    private BigDecimal crUnitCost = BigDecimal.ZERO;                            //CR-UNIT-COST
    private BigDecimal crFcCost = BigDecimal.ZERO;                              //CR-FC-COST
    private BigDecimal percent = BigDecimal.ZERO;                               //DB-PERCENT
    private BigDecimal netValue = BigDecimal.ZERO;                              //DB-NET-VALUE
    private String importFile = "";                                             //DB-IMPORT-FILE
    private String globalExceptOvr = " ";                                       //DB-GLOBAL-EXCEPT-OVR
    private String holdCalcType = " ";                                          //DB-HOLD-CALC-TYPE
    private BigDecimal holdPercent = BigDecimal.ZERO;                           //DB-HOLD-PERCENT
    private BigDecimal holdNetValue = BigDecimal.ZERO;                          //DB-HOLD-NET-VALUE
    private String sCalcType = " ";                                             //DB-S-CALC-TYPE
    private BigDecimal sPercent = BigDecimal.ZERO;                              //DB-S-PERCENT
    private BigDecimal sNetValue = BigDecimal.ZERO;                             //DB-S-NET-VALUE
    private BigDecimal miCost = BigDecimal.ZERO;                                //DB-MICOST
    private BigDecimal supplierCost = BigDecimal.ZERO;                          //DB-SUPPLIER-COST
    private BigDecimal itemMiCost = BigDecimal.ZERO;                            //DB-ITEM-MICOST
    private BigDecimal origItemCost = BigDecimal.ZERO;                          //DB-ORIG-ITEM-COST
    private BigDecimal listPrice = BigDecimal.ZERO;                             //DB-LIST-PRICE
    private BigDecimal initialCost = BigDecimal.ZERO;                           //DB-INITIAL-COST
    private BigDecimal totalRebate = BigDecimal.ZERO;                           //DB-TOTAL-REBATE
    private BigDecimal costThreshold = BigDecimal.ZERO;                         //DB-COST-THRESHOLD
    private BigDecimal maxThreshold = BigDecimal.ZERO;                          //DB-MAX-THRESHOLD
    private String sssZCodeMiLoc = " ";                                         //DB-SSS-ZCODE-MI-LOC
    private String sssZCodeMfr = " ";                                           //DB-SSS-ZCODE-MFR
    private String miLoc = "";                                                  //DB-MI-LOC
    private String miDivisionLoc = "";                                          //DB-MI-DIVISION-LOC
    private String miGroupLoc = "";                                             //DB-MI-GROUP-LOC
    private String miCorpLoc = "";                                              //DB-MI-CORP-LOC
    private String corpCd = "";                                                 //DB-CORP-CD
    private String customerNo = "";                                             //DB-CUSTOMER-NO
    private String billToCusT = "";                                             //DB-BILL-TO-CUST
    private String acct = "";                                                   //DB-ACCT
    private String mfrCtlNo = "";                                               //DB-MFR-CTL-NO
    private String mino = "";                                                   //DB-MINO
    private String itemNo = "";                                                 //DB-ITEM-NO
    private String itemCheck = " ";                                             //DB-ITEM-CHECK
    private String shipperCheck = " ";                                          //DB-SHIPPER-CHECK
    private String lcfToggle = " ";                                             //DB-LCF-TOGGLE
    private String clcToggle = " ";                                             //DB-CLC-TOGGLE
    private String prodGroupNo1 = "";                                           //DB-PROD-GROUP-NO-1
    private String prodGroupNo2 = "";                                           //DB-PROD-GROUP-NO-2
    private String prodGroupNo3 = "";                                           //DB-PROD-GROUP-NO-3
    private String prodGroupNo4 = "";                                           //DB-PROD-GROUP-NO-4
    private String mfgProdGroup = "";                                           // DB-MFG-PROD-GROUP
    private String shipperCtlNo = "";                                           //DB-SHIPPER-CTL-NO
    private int shipperLineNo = 0;                                              //DB-SHIPPER-LINE-NO
    private int shipperCMPntNo = 0;                                             //DB-SHIPPER-CMPNT-NO
    private String invoiceTypeCd = "";                                          //DB-INVOICE-TYPE-CD
    private String orderSourceCd = "";                                          //DB-ORDER-SOURCE-CD
    private String docType = "";                                                //DB-DOC-TYPE
    private String costAvail = " ";                                             //DB-COST-AVAIL
    private String manCostFlag = " ";                                           //DB-MAN-COST-FLAG
    private String edpNo = "";                                                  //DB-EDP-NO
    private String upcNo = "";                                                  //DB-UPC-NO
    private String orderCtlNo = "";                                             //DB-ORDER-CTL-NO
    private int orderLineNo = 0;                                                //DB-ORDER-LINE-NO
    private int orderLineSuf = 0;                                               //DB-ORDER-LINE-SUF
    private int orderCMPntLineNo = 0;                                           //DB-ORDER-CMPNT-LINE-NO
    private int orderCMPntLineSuf = 0;                                          //DB-ORDER-CMPNT-LINE-SUF

    private String fstShipCtlNo = "";                                           //DB-1ST-SHIP-CTL-NO
    private int fstShipLineNo = 0;                                              //DB-1ST-SHIP-LINE-NO
    private BigDecimal fstShipQtyBilled = BigDecimal.ZERO;                      //DB-1ST-SHIP-QTY-BILLED
    private int fstShipCMptLine = 0;                                            //DB-1ST-SHIP-CMPT-LINE
    private int fstShipHdrId = 0;                                               //DB-1ST-SHIP-HDR-ID
    private BigDecimal fstShipHdrQty = BigDecimal.ZERO;                         //DB-1ST-SHIP-HDR-QTY

    private String ppStartDate = "";                                            //DB-PP-START-DATE
    private String ppEndDate = "";                                              //DB-PP-END-DATE
    private String pcStartDate = "";                                            //DB-PC-START-DATE
    private String pcEndDate = "";                                              //DB-PC-END-DATE

    private String rebateFlag = " ";                                            //DB-REBATE-FLAG
    private String ss3001CusTNo = "";                                           //DB-SS3001-CUST-NO
    private String ss3001Error = "";                                            //DB-SS3001-ERROR

    private String planDesc1 = "";                                              //DB-PLAN-DESC1
    private String planDesc2 = "";                                              //DB-PLAN-DESC2
    private String planDesc3 = "";                                              //DB-PLAN-DESC3
    private String planDesc4 = "";                                              //DB-PLAN-DESC4
    private String planDesc5 = "";                                              //DB-PLAN-DESC5

    private String rebillInvoice = " ";                                         //DB-REBILL-INVOICE
    private String sssWorkOrderFlag = " ";                                      //DB-SSS-WORK-ORDER-FLAG
    private String workOrderFlag = " ";                                         //DB-WORK-ORDER-FLAG

    private String woMiLoc = "";                                                //DB-WO-MI-LOC
    private String woCtlNo = "";                                                //DB-WO-CTL-NO
    private int woLineNo = 0;                                                   //DB-WO-LINE-NO
    private int workOrderHdrId = 0;                                             //DB-WORK-ORDER-HDR-ID
    private int woHdrIdDelete = 0;                                              //DB-WO-HDR-ID-DELETE
    private int creditHdrId = 0;                                                //DB-CREDIT-HDR-ID
    private int partialWoHdrId = 0;                                             //DB-PARTIAL-WO-HDR-ID
    private int lineNo = 0;                                                     //DB-LINE-NO
    private String lineNoX = "";                                                //DB-LINE-NO-X REDEFINES


    //Order data header

    private int orderHdrId = 0;                                                 //DB-ORDER-HDR-ID
    private BigDecimal qty = BigDecimal.ZERO;                                   //DB-QTY
    private BigDecimal woOrderQty = BigDecimal.ZERO;                            //DB-WO-ORDER-QTY
    private BigDecimal creditQty = BigDecimal.ZERO;                             //DB-CREDIT-QTY
    private BigDecimal woQty = BigDecimal.ZERO;                                 //DB-WO-QTY
    private BigDecimal qtyOrdered = BigDecimal.ZERO;                            //DB-QTY-ORDERED
    private BigDecimal matQty = BigDecimal.ZERO;                                //DB-MAT-QTY
    private String matQtyX = "";                                                //DB-MAT-QTY-X REDEFINES DB-MAT-QTY

    private BigDecimal origPrice = BigDecimal.ZERO;                             //DB-ORIG-PRICE
    private BigDecimal costForPricing = BigDecimal.ZERO;                        //DB-COST-FOR-PRICING
    private BigDecimal origCost = BigDecimal.ZERO;                              //DB-ORIG-COST
    private BigDecimal finalCost = BigDecimal.ZERO;                             //DB-FINAL-COST
    private BigDecimal finalCostNoPpb = BigDecimal.ZERO;                        //DB-FINAL-COST-NO-PPB
    private BigDecimal tempFinalCost = BigDecimal.ZERO;                         //DB-TEMP-FINAL-COST
    private BigDecimal lpFinalCost = BigDecimal.ZERO;                           //DB-LP-FINAL-COST
    private BigDecimal allFinalCost = BigDecimal.ZERO;                          //DB-ALL-FINAL-COST
    private BigDecimal rebateCost = BigDecimal.ZERO;                            //DB-REBATE-COST
    private BigDecimal rebateCostNoPpb = BigDecimal.ZERO;                       //DB-REBATE-COST-NO-PPB
    private BigDecimal allRebates = BigDecimal.ZERO;                            //DB-ALL-REBATES

    //Order data detail

    private int detailSeq = 0;                                                  //DB-DETAIL-SEQ
    private String prdType = "";                                                //DB-PRD-TYPE
    private String prdId = "";                                                  //DB-PRD-ID
    private String motionProdId = "";                                           //DB-MOTION-PROD-ID
    private String suppApVendorNo = "";                                         //DB-SUPP-AP-VENDOR-NO
    private String vendorNo = "";                                               //DB-VENDOR-NO
    private String suppMfrCtlNo = "";                                           //DB-SUPP-MFR-CTL-NO
    private String planProductDesc = "";                                        //DB-PLAN-PRODUCT-DESC


    private BigDecimal calcValue = BigDecimal.ZERO;                             //DB-CALC-VALUE
    private BigDecimal sCalcValue = BigDecimal.ZERO;                            //DB-S-CALC-VALUE
    private BigDecimal startingCost = BigDecimal.ZERO;                          //DB-STARTING-COST
    private BigDecimal simStartingCost = BigDecimal.ZERO;                       //DB-SIM-STARTING-COST
    private BigDecimal rebateAmount = BigDecimal.ZERO;                          //DB-REBATE-AMOUNT
    private BigDecimal sharedRebateAmt = BigDecimal.ZERO;                       //DB-SHARED-REBATE-AMT
    private BigDecimal retainedRebateAmt = BigDecimal.ZERO;                     //DB-RETAINED-REBATE-AMT
    private BigDecimal endingCost = BigDecimal.ZERO;                            //DB-ENDING-COST
    private BigDecimal startingCostZero = BigDecimal.ZERO;                      //DB-STARTING-COST-ZERO
    private BigDecimal rebateAmountZero = BigDecimal.ZERO;                      //DB-REBATE-AMOUNT-ZERO
    private BigDecimal endingCostZero = BigDecimal.ZERO;                        //DB-ENDING-COST-ZERO


    private String invoiceCtlNo = "";                                           //DB-INVOICE-CTL-NO
    private String rebateProcessDate = "";                                      //DB-REBATE-PROCESS-DATE
    private String natlAcct = "";                                               //DB-NATL-ACCT
    private String natlAcctNo = "";                                             //DB-NATL-ACCT-NO
    private String ignored = " ";                                               //DB-IGNORED
    private String rebateStatus = "";                                           //DB-REBATE-STATUS
    private String reasonCode = "";                                             //DB-REASON-CODE
    private String holdIgnored = " ";                                           //DB-HOLD-IGNORED
    private String holdRebateStatus = "";                                       //DB-HOLD-REBATE-STATUS
    private String holdReasonCode = "";                                         //DB-HOLD-REASON-CODE

}
