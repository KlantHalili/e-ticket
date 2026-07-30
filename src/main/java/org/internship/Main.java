package org.internship;

import org.internship.Entities.*;
import org.internship.Enums.FineStatus;
import org.internship.Services.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
        public static void main(String[] args) {
            CitizenService citizenService = new CitizenService();
            HumanService policeService = new HumanService();
            VehicleService vehicleService = new VehicleService();
            FineService fineService = new FineService();
            PaymentService paymentService = new PaymentService();

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("""
                ---------------------------
                1. Create Human
                2. Create Police
                3. Create Citizen
                4. Regjistro Makine
                5. Regjistro Gjobe
                6. Anullo Gjobe
                7. Paguaj Gjobe
                8. C'regjistro Makine
                9. Shfaq gjoba te papaguara per makine
                10. Shfaq gjoba te paguara nga qytetari
                0. Exit
                ---------------------------
            """);

                int choice = sc.nextInt();
                sc.nextLine();

                try {
                    switch (choice) {
                        case 1 -> {
                            System.out.print("First name: ");
                            String fn = sc.nextLine();
                            System.out.print("Last name: ");
                            String ln = sc.nextLine();
                            Human h = new Human(fn, ln, LocalDate.of(1990,1,1),
                                    fn.toLowerCase()+"@mail.com","111-111");
                            System.out.println("Human created: " + h.getFirstName()+" "+h.getLastName());
                        }
                        case 2 -> {
                            System.out.print("Badge number: ");
                            Long badge = sc.nextLong();
                            Police p = new Police(badge);
                            policeService.createPolice(p);
                            System.out.println("Police created: " + badge);
                        }
                        case 3 -> {
                            System.out.print("Passport ID: ");
                            Long passport = sc.nextLong();
                            Citizen c = new Citizen(passport);
                            citizenService.createCitizen(c);
                            System.out.println("Citizen created: " + passport);
                        }
                        case 4 -> {
                            System.out.print("Citizen ID: ");
                            Long cid = sc.nextLong();
                            sc.nextLine();
                            System.out.print("Plate: ");
                            String plate = sc.nextLine();
                            Vehicle v = new Vehicle(
                                    plate,
                                    "BMW",
                                    LocalDate.of(2015, 1, 1),
                                    "Black"
                            );
                            vehicleService.addCarToCitizen(cid,v);
                            System.out.println("Vehicle registered: " + plate);
                        }
                        case 5 -> {
                            System.out.print("Police ID: ");
                            Long pid = sc.nextLong();
                            sc.nextLine();
                            System.out.print("Plate: ");
                            String plate = sc.nextLine();
                            System.out.print("Description: ");
                            String desc = sc.nextLine();
                            System.out.print("Amount: ");
                            BigDecimal amt = sc.nextBigDecimal();
                            fineService.createFine(pid,plate,desc,amt);
                            System.out.println("Fine registered: " + desc+" "+amt);
                        }
                        case 6 -> {
                            System.out.print("Fine ID: ");
                            Long fid = sc.nextLong();
                            Fine f = fineService.read(fid);
                            f.setFineStatus(FineStatus.CANCELLED);
                            fineService.update(f);
                            System.out.println("Fine cancelled: " + fid);
                        }
                        case 7 -> {
                            System.out.print("Fine ID: ");
                            Long fid = sc.nextLong();
                            System.out.print("Citizen ID: ");
                            Long cid = sc.nextLong();
                            System.out.print("Amount: ");
                            BigDecimal amt = sc.nextBigDecimal();
                            Citizen c = citizenService.read(cid);
                            paymentService.payFine(fid,c,amt);
                            System.out.println("Fine paid: " + fid);
                        }
                        case 8 -> {
                            System.out.print("Vehicle ID: ");
                            Long vid = sc.nextLong();
                            vehicleService.delete(vid);
                            System.out.println("Vehicle deregistered: " + vid);
                        }
                        case 9 -> {
                            System.out.print("Plate: ");
                            String plate = sc.nextLine();
                            vehicleService.printUnpaidFinesByPlate(plate);
                        }
                        case 10 -> {
                            System.out.print("Citizen ID: ");
                            Long cid = sc.nextLong();
                            citizenService.printPaidFines(cid);
                        }
                        case 0 -> {
                            org.internship.utils.HibernateUtil.shutdown();
                            System.out.println("Goodbye!");
                            return;
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }