package org.internship.Entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import org.internship.Enums.FineStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "Gjobat")
@org.hibernate.annotations.Check(constraints = "Fine_amount > 0")
public class Fine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(name = "Description", length = 50, nullable = false)
    private String description;

    @Positive(message = "Fine amount must be greater than zero")
    @Column(name = "Fine_amount", precision = 10, scale = 2, nullable = false)
    private BigDecimal fineAmount;

    @ManyToOne
    @JoinColumn(name = "police_id")
    private Police police;

    @ManyToOne
    @JoinColumn(name = "vehicle_plate")
    private Vehicle vehicle;

    @Column(name = "status", nullable = false)
    private FineStatus fineStatus;

    @Column(name = "time", nullable = false)
    private LocalDateTime localDate;

    public Fine(){};
    public Fine(String description, BigDecimal fineAmount){
        this.description = description;
        this.fineAmount = fineAmount;
        this.fineStatus = FineStatus.PENDING;
    }
}
