package org.entity;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "PLANPROFILE")
@IdClass(PlanProfilesId.class)
public class PlanProfiles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @SequenceGenerator(
            name = "plan_seq",
            sequenceName = "PLAN_ID_SEQ",
            initialValue = 1,
            allocationSize = 20
    )
    @Column(name = "PLAN_ID", nullable = false)
    private Integer planId;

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

    @Column(name = "ALL_CUSTOMERS", length = 1, nullable = false)
    private String allCustomers;

    @Column(name = "AP_VENDOR_NO", length = 6, nullable = false)
    private String apVendorNo;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDateTime creationTmstmp;

    @Column(name = "CREATION_USERID", length = 8, nullable = false)
    private String creationUserId;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDateTime lastUpdTmstmp;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private String lastUpdUserId;

    @Column(name = "PLAN_DETAILS", length = 1000, nullable = false)
    private String planDetails;

    @Column(name = "EXEC_PRICE_PROT_JOB", length = 1, nullable = false)
    private String execPriceProtJob = "N";

    @Column(name = "LAST_PRICE_PROT_RUNDATE", nullable = false)
    private LocalDateTime lastPriceProtRunDate;

    @Column(name = "LAST_PRICE_PROT_INVDATE", nullable = false)
    private LocalDate lastPriceProtInvDate = LocalDate.parse("1900-01-01");

    @Column(name = "DEF_REBATE_STATUS", length = 2, nullable = false)
    private String defRebateStatus = "IN";

    @Column(name = "TXN_SCHEDULED_FLAG", length = 1, nullable = false)
    private String txnScheduledFlag;

    @Column(name = "TXN_START_DATE", nullable = false)
    private LocalDate txnStartDate;

    @Column(name = "TXN_END_DATE", nullable = false)
    private LocalDate txnEndDate;

    @Column(name = "TXN_RUN_DATE", nullable = false)
    private LocalDate txnRunDate;

    @Column(name = "GLOBAL_EXCEPTIONS", length = 1, nullable = false)
    private String globalExceptions;

    @Column(name = "INCLUDE_MTO", length = 1, nullable = false)
    private String includeMto;

    @Column(name = "ALLOW_MFR_AUTO_RENEW", length = 1, nullable = false)
    private String allowMfrAutoRenew = "N";

}
