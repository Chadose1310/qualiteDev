package net.api.facturify.dto;

import java.math.BigDecimal;

public class TotalDetail {
    private BigDecimal totalHt;
    private BigDecimal totalTva;
    private BigDecimal totalTtc;

    public TotalDetail(BigDecimal totalHt, BigDecimal totalTva, BigDecimal totalTtc) {
        this.totalHt = totalHt;
        this.totalTva = totalTva;
        this.totalTtc = totalTtc;
    }

    public BigDecimal getTotalHt() {
        return totalHt;
    }

    public void setTotalHt(BigDecimal totalHt) {
        this.totalHt = totalHt;
    }

    public BigDecimal getTotalTva() {
        return totalTva;
    }

    public void setTotalTva(BigDecimal totalTva) {
        this.totalTva = totalTva;
    }

    public BigDecimal getTotalTtc() {
        return totalTtc;
    }

    public void setTotalTtc(BigDecimal totalTtc) {
        this.totalTtc = totalTtc;
    }
}
