package org.internship.Services;

import jakarta.validation.constraints.Positive;
import lombok.NoArgsConstructor;
import org.internship.Entities.Citizen;
import org.internship.Entities.Fine;
import org.internship.Entities.Payment;
import org.internship.Enums.FineStatus;
import org.internship.Enums.PaymentStatus;
import org.internship.Repositories.CitizenRepo;
import org.internship.Repositories.FineRepo;
import org.internship.Repositories.PaymentRepo;
import org.internship.Repositories.PoliceRepo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
public class PaymentService {
    private FineRepo fineRepo;
    private CitizenRepo citizenRepo;
    private PoliceRepo policeRepo;
    private PaymentRepo paymentRepo;

    public PaymentService(FineRepo fineRepo, CitizenRepo citizenRepo, PoliceRepo policeRepo, PaymentRepo paymentRepo){
        this.citizenRepo = citizenRepo;
        this.policeRepo = policeRepo;
        this.fineRepo = fineRepo;
        this.paymentRepo = paymentRepo;
    }
    public void payFine(Long fineId, Citizen citizen, @Positive BigDecimal amount){
        Fine fine = fineRepo.read(fineId);
        if(fine==null){
            throw new IllegalArgumentException("Gjoba nuk u gjend");
        }
        Payment payment = new Payment(citizen, fine, amount);
        payment.setLocalDateTime(LocalDateTime.now());
        if(fine.getFineStatus().equals(FineStatus.PAID)){
            throw new IllegalArgumentException("Gjoba eshte paguar already");
        }
        if(fine.getFineStatus().equals(FineStatus.CANCELLED)){
            throw new IllegalArgumentException("Kjo gjobe eshte anulluar dhe nuk mund te paguhet");
        }
        if(amount.compareTo(fine.getFineAmount()) < 0){
            payment.setPaymentStatus(PaymentStatus.UNSUCCESSFUL);
            paymentRepo.create(payment);
            throw new IllegalArgumentException("Kredit i pamjaftueshem per te paguar gjoben");
        }
        payment.setPaymentStatus(PaymentStatus.SUCCESSFUL);
        fine.setFineStatus(FineStatus.PAID);
        fineRepo.update(fine);
        paymentRepo.create(payment);
    }
}
