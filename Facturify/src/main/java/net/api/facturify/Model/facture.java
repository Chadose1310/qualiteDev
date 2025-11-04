package net.api.facturify.Model;

import jakarta.persistence.*;
import net.api.facturify.Enum.StatusFacture;
import net.api.facturify.Convertor.Convert;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Entity
@Table(name = "facture")
public class facture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_facture")
    private int id;

    @Column(name = "date_facture")
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StatusFacture status;

    @ManyToOne
    @JoinColumn(name = "id_client")
    private client client;

    @OneToOne
    @JoinColumn(name = "id_caisse")
    private caisse caisse;

    @Column(precision = 19, scale = 2)
    private BigDecimal totalHt;

    @Column(precision = 19, scale = 2)
    private BigDecimal totalTva;

    @Column(precision = 19, scale = 2)
    private BigDecimal totalTtc;

    private int paidCents;
    private int remainingCents;

    public facture() {
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public StatusFacture getStatus() {
        return status;
    }

    public void setStatus(StatusFacture status) {
        this.status = status;
    }

    public client getClient() {
        return client;
    }

    public void setClient(client client) {
        this.client = client;
    }

    public caisse getCaisse() {
        return caisse;
    }

    public void setCaisse(caisse caisse) {
        this.caisse = caisse;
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

    public int getPaidCents() {
        return paidCents;
    }

    public void setPaidCents(int paidCents) {
        this.paidCents = paidCents;
    }

    public int getRemainingCents() {
        return remainingCents;
    }

    public void setRemainingCents(int remainingCents) {
        this.remainingCents = remainingCents;
    }

    public void initialize(BigDecimal totalHt, BigDecimal totalTva, BigDecimal totalTtc) {
        if (totalHt.signum() < 0) {
            throw new IllegalArgumentException("totalHt ne doit pas etre negatif");
        }
        if (totalTva.signum() < 0) {
            throw new IllegalArgumentException("totalTva ne doit pas etre negatif");
        }
        if (totalTtc.signum() < 0) {
            throw new IllegalArgumentException("totalTtc ne doit pas etre negatif");
        }


        this.status = StatusFacture.DRAFT;
        this.totalHt = totalHt.setScale(2, RoundingMode.HALF_UP);
        this.totalTva = totalTva.setScale(2, RoundingMode.HALF_UP);
        this.totalTtc=totalHt.add(totalTva).setScale(2, RoundingMode.HALF_UP);
        this.paidCents = 0;
        setRemainingCents(Convert.toCents(this.totalTtc));

        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        assertConsistent();
    }

    private void assertConsistent() {
        BigDecimal recomputedTtc = this.totalHt.add(this.totalTva).setScale(2, RoundingMode.HALF_UP);
        if (this.totalTtc == null || this.totalTtc.compareTo(recomputedTtc) != 0) {
            throw new IllegalStateException("totalTtc incohérent avec ht+tva");
        }
        if (this.paidCents < 0) {
            throw new IllegalStateException("paidCents négatif");
        }
        int expectedRemaining = Convert.toCents(this.totalTtc) - this.paidCents;
        if (this.remainingCents < 0 || this.remainingCents != expectedRemaining) {
            throw new IllegalStateException("remainingCents incohérent");
        }
    }

    public void markPendingPayment() {
        if (this.status != StatusFacture.DRAFT) {
            throw new IllegalStateException("status inconsistent");
        }
        this.status = StatusFacture.PENDING_PAYMENT;
    }

    public void applyPayment(int amountCents) {
        if (this.status != StatusFacture.PENDING_PAYMENT) {
            throw new IllegalStateException("Facture non payable (status != PENDING_PAYMENT)");
        }
        if (amountCents <= 0) {
            throw new IllegalArgumentException("amountCents doit être > 0");
        }
        if (amountCents > this.remainingCents) {
            throw new IllegalArgumentException("amountCents dépasse le restant");
        }
        this.paidCents += amountCents;
        this.remainingCents = Convert.toCents(totalTtc) - paidCents;
        if (this.remainingCents==0) {
            this.status = StatusFacture.PAID;
        }
        assertConsistent();
    }
    public boolean isPaid() {
        return this.status == StatusFacture.PAID;
    }
    }
