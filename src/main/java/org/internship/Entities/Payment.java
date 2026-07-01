package org.internship.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;
import org.internship.Enums.FineStatus;
import org.internship.Enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="Pagesat")
@Getter
@Setter
public class Payment {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long Id;

    @ManyToOne
    @JoinColumn(name = "citizen_id")
    private Citizen citizen;

    @OneToOne
    @JoinColumn(name = "fine_id")
    private Fine fine;

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "pagesa_timestamp", nullable = false)
    private LocalDateTime localDateTime;

    @Column(name = "Status", nullable = false)
    private PaymentStatus paymentStatus;

    public Payment(){};

    public Payment(Citizen citizen, Fine fine, BigDecimal amount){
        this.citizen = citizen;
        this.fine = fine;
        this.localDateTime = LocalDateTime.now();
        this.amount = amount;
        if(this.amount.compareTo(this.fine.getFineAmount()) >= 0){
            this.paymentStatus = PaymentStatus.SUCCESSFUL;
        } else {
            this.paymentStatus = PaymentStatus.UNSUCCESSFUL;
        }
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
        updatePaymentStatus();
    }

    private void updatePaymentStatus() {
        if (this.amount.compareTo(this.fine.getFineAmount()) >= 0) {
            paymentStatus = PaymentStatus.SUCCESSFUL;
        } else {
            paymentStatus = PaymentStatus.UNSUCCESSFUL;
        }
    }
}
