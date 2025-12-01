package org.example;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Switches {
    private char rows_check='N';                    //Switches S-ROWS-CHECK
    public boolean isMoreRows() {
        return rows_check=='Y';                     //Switches S-MORE-ROWS
    }
    public boolean isNoMoreRows() {
        return rows_check=='N';                     //Switches S-NO-MORE-ROWS
    }
    private char temp_rows_check='N';               //Switches S-TEMP-ROWS-CHECK
    public boolean isMoreTempRows() {
        return temp_rows_check=='Y';                //Switches S-MORE-TEMP-ROWS
    }
    public boolean isNoMoreTempRows() {
        return temp_rows_check=='N';                //Switches S-NO-MORE-TEMP-ROWS
    }
    private char temp_table_check='N';              //Switches S-TEMP-TABLE-CHECK
    public boolean isTemptableCreated() {
        return temp_table_check=='Y';               //Switches S-TEMP-TABLE-CREATED
    }
    public boolean isTemptableNotCreated() {
        return temp_table_check=='N';               //Switches S-TEMP-TABLE-NOT-CREATED
    }
    private char items_check='N';                   //Switches S-ITEMS-CHECK
    public boolean isMoreItems() {
        return items_check=='Y';                    //Switches S-MORE-ITEMS
    }
    public boolean isNoMoreItems() {
        return items_check=='N';                    //Switches S-NO-MORE-ITEMS
    }
    private char shipper_check='P';                 //Switches S-SHIPPER-CHECK
    public boolean processShipper() {
        return shipper_check=='P';                  //Switches S-PROCESS-SHIPPER
    }
    public boolean skipShipper() {
        return shipper_check=='S';                  //Switches S-SKIP-SHIPPER
    }

    //Change ID: WH1126
    private char work_order_check='N';              //Switches S-WORK-ORDER-CHECK
    public boolean workOrderFound() {
        return work_order_check=='Y';               //Switches S-WORK-ORDER-FOUND
    }
    public boolean workOrderNotFound() {
        return work_order_check=='N';               //Switches S-WORK-ORDER-NOT-FOUND
    }

    //Change ID: WH1126
    private char wo_rows_check='N';                 //Switches S-WO-ROWS-CHECK
    public boolean moreWoRows() {
        return wo_rows_check=='Y';                  //Switches S-MORE-WO-ROWS
    }
    public boolean noMoreWoRows() {
        return wo_rows_check=='N';                  //Switches S-NO-MORE-WO-ROWS
    }

    //Change ID: WH0513
    private char ps_wo_rows_check='N';              //Switches S-PS-WO-ROWS-CHECK
    public boolean morePsWoRows() {
        return ps_wo_rows_check=='Y';               //Switches S-MORE-PS-WO-ROWS
    }
    public boolean noMorePsWoRows() {
        return ps_wo_rows_check=='N';               //Switches S-NO-MORE-PS-WO-ROWS
    }

    //Change ID: P36671
    private char process_types_check='C';           //Switches S-PROCESS_TYPE_CHECK
    public boolean processComponents() {
        return process_types_check=='C';            //Switches S-PROCESS-COMPONENTS
    }
    public boolean processItems() {
        return process_types_check=='I';            //Switches S-PROCESS-ITEMS
    }

    private  char hdr_check='N';                    //Switches S-HDR-CHECK
    public boolean hdrWritten() {
        return hdr_check=='Y';                      //Switches S-HDR-WRITTEN
    }
    public boolean hdrNoteWritten() {
        return hdr_check=='N';                      //Switches S-HDR-NOT-WRITTEN
    }

    //Change ID: P39796
    private char ppb_plan_check='N';                //Switches S-PPB-PLAN-CHECK
    public boolean ppbPlanProceed() {
        return ppb_plan_check=='Y';                 //Switches S-PPB-PLAN-PROCESSED
    }
    public boolean ppbPlanNotProceed() {
        return ppb_plan_check=='N';                 //Switches S-PPB-PLAN-NOT-PROCESSED
    }

    private char net_calc_type_check='N';           //Switches S-NET-CALC-TYPE-CHECK
    public boolean netCalcTypeFound() {
        return net_calc_type_check=='Y';            //Switches S-NET-CALC-TYPE-FOUND
    }
    public boolean netCalcTypeNotFound() {
        return net_calc_type_check=='N';            //Switches S-NET-CALC-TYPE-NOT-FOUND
    }
    private char invoice_type_check='D';            //Switches S-INVOICE-TYPE-CHECK
    public boolean creditInvoiceType() {
        return invoice_type_check=='C';             //Switches S-CREDIT-INVOICE-TYPE
    }
    public boolean debitInvoiceType() {
        return invoice_type_check=='D';             //Switches S-DEBIT-INVOICE-TYPE
    }
    private char shared_corp_net_check='N';         //Switches S-SHARED-CORP-NET-CHECK
    public boolean sharedCorpNetYes() {
        return shared_corp_net_check=='Y';          //Switches S-SHARED-CORP-NET-YES
    }
    public boolean sharedCorpNetNo() {
        return shared_corp_net_check=='N';          //Switches S-SHARED-CORP-NET-NO
    }

    private char shared_local_net_check='N';        //Switches S-SHARED-LOCAL-NET-CHECK
    public boolean sharedLocalNetYes() {
        return shared_local_net_check=='Y';         //Switches S-SHARED-LOCAL-NET-YES
    }
    public boolean sharedLocalNetNo() {
        return shared_local_net_check=='N';         //Switches S-SHARED-LOCAL-NET-NO
    }

    private char retained_corp_net_check='N';       //Switches S-RETAINED-CORP-NET-CHECK
    public boolean retainedCorpNetYes() {
        return retained_corp_net_check=='Y';        //Switches S-RETAINED-CORP-NET-YES
    }
    public boolean retainedCorpNetNo() {
        return retained_corp_net_check=='N';        //Switches S-RETAINED-CORP-NET-NO
    }

    private char retained_local_net_check='N';      //Switches S-RETAINED-LOCAL-NET-CHECK
    public boolean retainedLocalNetYes() {
        return retained_local_net_check=='Y';       //Switches S-RETAINED-LOCAL-NET-YES
    }
    public  boolean retainedLocalNetNo() {
        return retained_local_net_check=='N';       //Switches S-RETAINED-LOCAL-NET-NO
    }

    private char shared_plan_check='N';             //Switches S-SHARED-PLAN-CHECK
    public boolean sharedPlanYes() {
        return shared_plan_check=='Y';              //Switches S-SHARED-PLAN-YES
    }
    public boolean sharedPlanNo() {
        return shared_plan_check=='N';              //Switches S-SHARED-PLAN-NO
    }

    //Change ID: WH0708
    private char mixed_plan_check='I';              //Switches S-MIXED-PLAN-CHECK
    public boolean startMixedPlan() {
        return mixed_plan_check=='S';               //Switches S-START-MIXED-PLAN
    }
    public boolean finishMixedPlan() {
        return mixed_plan_check=='F';               //Switches S-FINISH-MIXED-PLAN
    }
    public boolean notMixedPlan() {
        return mixed_plan_check=='I';               //Switches S-NOT-MIXED-PLAN
    }

    private char cusT_cost_to_use_check = 'F';      //Switches S-CUST-COST-TO-USE-CHECK
    public boolean useFullCost() {
        return cusT_cost_to_use_check=='F';         //Switches S-USE-FULL-COST
    }
    public boolean UseCostLessPct() {
        return cusT_cost_to_use_check=='L';         //Switches S-USE-COST-LESS-PCT
    }

    private char customer_plan_check='P';           //Switches S-CUSTOMER-PLAN-CHECK
    public boolean processCustomerPlan() {
        return customer_plan_check=='P';            //Switches S-PROCESS-CUSTOMER-PLAN
    }
    public boolean skipCustomerPlan() {
        return customer_plan_check=='S';            //Switches S-SKIP-CUSTOMER-PLAN
    }

    //Change ID: WH0518
    private  char transaction_check='P';            //Switches S-TRANSACTION-CHECK
    public boolean processTransaction() {
        return transaction_check=='P';              //Switches S-PROCESS-TRANSACTION
    }
    public boolean denyTransaction() {
        return transaction_check=='D';              //Switches S-DENY-TRANSACTION
    }

    //Change ID: P30741
    private  char reject_code_check='V';            //Switches S-REJECT-CODE-CHECK
    public boolean rejectCodeValid() {
        return reject_code_check=='V';              //Switches S-REJECT-CODE-VALID
    }
    public boolean rejectCodeNotValid() {
        return reject_code_check=='N';              //Switches S-REJECT-CODE-NOT-VALID
    }

    //Change ID: P37278
    private  char rebate_check='Y';            //Switches S-REBATE-CHECK
    public boolean rebateValid() {
        return rebate_check=='Y';              //Switches S-REBATE-VALID
    }
    public boolean rebateNotValid() {
        return rebate_check=='N';              //Switches S-REBATE-NOT-VALID
    }

    //Change ID: P30833
    private  char global_except_loc_check='N';            //Switches S-GLOBAL-EXCEPT-LOC-CHECK
    public boolean globalExceptLocNotFound() {
        return global_except_loc_check=='N';              //Switches S-GLOBAL-EXCEPT-LOC-NOT-FOUND
    }
    public boolean globalExceptLocFound() {
        return global_except_loc_check=='F';              //Switches S-GLOBAL-EXCEPT-LOC-FOUND
    }

    //Change ID: P30833
    private  char global_except_item_check='N';            //Switches S-GLOBAL-EXCEPT-ITEM-CHECK
    public boolean globalExceptItemNotFound() {
        return global_except_item_check=='N';              //Switches S-GLOBAL-EXCEPT-ITEM-NOT-FOUND
    }
    public boolean globalExceptItemFound() {
        return global_except_item_check=='F';              //Switches S-GLOBAL-EXCEPT-ITEM-FOUND
    }

    //Change ID: P37875
    private  char miaP_supplier_check='N';            //Switches S-MIAP-SUPPLIER-CHECK
    public boolean miaPSupplier() {
        return miaP_supplier_check=='Y';              //Switches S-MIAP-SUPPLIER
    }
    public boolean NotMiaPSupplier() {
        return miaP_supplier_check=='N';              //Switches S-NOT-MIAP-SUPPLIER
    }

    //Change ID: P40901
    private  char class_c_mfr_check='N';            //Switches S-CLASS-C-MFR-CHECK
    public boolean classCMfr() {
        return class_c_mfr_check=='Y';              //Switches S-CLASS-C-MFR
    }
    public boolean NotClassCMfr() {
        return class_c_mfr_check=='N';              //Switches S-NOT-CLASS-C-MFR
    }


}
