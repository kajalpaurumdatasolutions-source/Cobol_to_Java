package org.example;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter

public class Accumulator {
    private int temp_rows=0;                            //Accumulator A-TEMP-ROWS
    private int plan_count=0;                           //Accumulator A-PLAN-COUNT
    // Change ID: P40407
    private int ppb_plan_count=0;                       //Accumulator A-PPB-PLAN-COUNT
    // Change ID: WH1113
    private int wo_rows=0;                              //Accumulator A-WO-ROWS
    // Change ID: D34185
    private BigDecimal total_rebate=BigDecimal.ZERO;    //Accumulator A-TOTAL-REBATE
}
