package org.internship;
import org.internship.Entities.Citizen;
import org.internship.Entities.Fine;
import org.internship.Enums.FineStatus;
import org.internship.Repositories.CitizenRepo;
import org.internship.Repositories.FineRepo;
import org.internship.Repositories.PaymentRepo;
import org.internship.Repositories.PoliceRepo;
import org.internship.Services.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
public class PaymentServiceTests {
    private FineRepo fineRepo;
    private CitizenRepo citizenRepo;
    private PoliceRepo policeRepo;
    private PaymentRepo paymentRepo;

    private PaymentService paymentService;

    private Citizen citizen;
    private Fine fine;

    @BeforeEach
    void setUp() {

        fineRepo = mock(FineRepo.class);
        citizenRepo = mock(CitizenRepo.class);
        policeRepo = mock(PoliceRepo.class);
        paymentRepo = mock(PaymentRepo.class);

        paymentService = new PaymentService(
                fineRepo,
                citizenRepo,
                policeRepo,
                paymentRepo
        );
        citizen = new Citizen();

        fine = new Fine();
        fine.setFineAmount(new BigDecimal("100"));
        fine.setFineStatus(FineStatus.CONFIRMED);
    }


    @Test
    void shouldPayFineSuccessfully() {
        when(fineRepo.read(1L)).thenReturn(fine);
        paymentService.payFine(1L, citizen, new BigDecimal("100"));
        verify(fineRepo).update(fine);
        verify(paymentRepo).create(any());
    }

    @Test
    void shouldThrowWhenFineNotFound() {
        when(fineRepo.read(1L)).thenReturn(null);
        assertThrows(
                IllegalArgumentException.class,
                () -> paymentService.payFine(1L, citizen, new BigDecimal("100"))
        );
        verify(fineRepo, never()).update(any());
        verify(paymentRepo, never()).create(any());
    }

    @Test
    void shouldThrowWhenFineAlreadyPaid() {
        fine.setFineStatus(FineStatus.PAID);
        when(fineRepo.read(1L)).thenReturn(fine);
        assertThrows(
                IllegalArgumentException.class,
                () -> paymentService.payFine(1L, citizen, new BigDecimal("100"))
        );
        verify(fineRepo, never()).update(any());
        verify(paymentRepo, never()).create(any());
    }

    @Test
    void shouldThrowWhenFineCancelled() {
        fine.setFineStatus(FineStatus.CANCELLED);
        when(fineRepo.read(1L)).thenReturn(fine);
        assertThrows(
                IllegalArgumentException.class,
                () -> paymentService.payFine(1L, citizen, new BigDecimal("100"))
        );
        verify(fineRepo, never()).update(any());
        verify(paymentRepo, never()).create(any());
    }

    @Test
    void shouldCreateUnsuccessfulPaymentWhenAmountIsInsufficient() {
        fine.setFineStatus(FineStatus.CONFIRMED);
        fine.setFineAmount(new BigDecimal("100"));
        when(fineRepo.read(1L)).thenReturn(fine);
        assertThrows(
                IllegalArgumentException.class,
                () -> paymentService.payFine(1L, citizen, new BigDecimal("50"))
        );
        verify(paymentRepo).create(any());
        verify(fineRepo, never()).update(any());
        assertEquals(FineStatus.CONFIRMED, fine.getFineStatus());
    }
}
