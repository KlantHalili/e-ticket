package org.internship;

import org.internship.Entities.*;
import org.internship.Enums.FineStatus;
import org.internship.Enums.UserRole;
import org.internship.Services.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CitizenService citizenService = new CitizenService();
        HumanService humanService = new HumanService();
        VehicleService vehicleService = new VehicleService();
        FineService fineService = new FineService();
        PaymentService paymentService = new PaymentService();
        Human human1 = new Human("Klanti", "Halili", "17/9/1999", "klanti@something.com", "0685423564");
        human1.setUserRole(UserRole.POLICE);
        Human human2 = new Human("Nazmi", "Halili", "17/9/1999", "klantiii@something.com", "0685453564");
        human2.setUserRole(UserRole.POLICE);
        humanService.createPolice(human1, 245670L);
        humanService.createPolice(human2, 545134L);
        Human human3 = new Human("BLabla", "Lablab", "12/5/2001", "BLabla@sdhuiawd.com", "5467654");
        human3.setUserRole(UserRole.CITIZEN);
        Citizen citizen = new Citizen(546878L);
        Vehicle makina1 = new Vehicle("AA056VL", "Peugot", "12/12/2006", "Red");
        citizen.addVehicle(makina1);
        citizenService.createCitizen(citizen);
        vehicleService.addCarToCitizen(citizen, makina1);
    }
}
