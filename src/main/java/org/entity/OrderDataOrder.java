package org.entity;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ORDER_DATA_ORDER")
@IdClass(OrderDataOrderId.class)

public class OrderDataOrder {

    @Id
    @Column(name = "MI_LOC", length = 4, nullable = false)
    private String miLoc;

    @Column(name = "ORDER_CTL_NO", length = 10, nullable = false)
    private String orderCtlNo;

    @Column(name = "ORDER_LINE_NO", nullable = false)
    private Integer orderLineNo;

    @Column(name = "ORDER_LINE_SUF", nullable = false)
    private Integer orderLineSuf;

    @Column(name = "CMPNT_LINE_NO", nullable = false)
    private Integer cmPntLineNo;

    @Id
    @Column(name = "ORDER_DATA_HEADER_ID", nullable = false)
    private Integer orderDataHeaderId;

    @Column(name = "CREATION_TMSTMP", nullable = false)
    private LocalDateTime creationTmsTmp;

    @Column(name = "CREATION_USERID", length = 8, nullable = false)
    private String creationUserid;

    @Column(name = "LAST_UPD_TMSTMP", nullable = false)
    private LocalDateTime lastUpdTmsTmp;

    @Column(name = "LAST_UPD_USERID", length = 8, nullable = false)
    private String lastUpdUserid;

    @Column(name = "WORK_ORDER_FLAG", length = 1, nullable = false)
    private String workOrderFlag;

    @Column(name = "WO_MI_LOC", length = 4, nullable = false)
    private String woMiLoc;

    @Column(name = "WO_CTL_NO", length = 8, nullable = false)
    private String woCtlNo;

    @Column(name = "WO_LINE_NO", nullable = false)
    private Integer woLineNo;
}
