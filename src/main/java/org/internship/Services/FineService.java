package org.internship.Services;

import org.internship.Entities.*;
import org.internship.Enums.FineStatus;
import org.internship.Enums.PaymentStatus;
import org.internship.Enums.UserRole;
import org.internship.Repositories.FineRepo;
import org.internship.Repositories.PaymentRepo;
import org.internship.Repositories.PoliceRepo;
import org.internship.Repositories.VehicleRepo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FineService {
    private FineRepo fineRepo;
    private VehicleRepo vehicleRepo;
    private PoliceRepo policeRepo;

    public FineService(){
        this.fineRepo = new FineRepo();
        this.vehicleRepo = new VehicleRepo();
        this.policeRepo = new PoliceRepo();
    }

    public void createFine(Long policeId, String carPlate, String description, BigDecimal amount){
        Police police = policeRepo.read(policeId);
        if(police==null){
            throw new IllegalArgumentException("Polici nuk gjendet ne database");
        }
        Vehicle makina = vehicleRepo.findByPlate(carPlate);
        if(makina==null){
            throw new IllegalArgumentException("Makina nuk gjendet ne database");
        }
        Fine fine = new Fine(description, amount);
        fine.setLocalDate(LocalDateTime.now());
        fine.setPolice(police);
        fine.setVehicle(makina);
        fine.setFineStatus(FineStatus.CONFIRMED);
        fineRepo.create(fine);
    }

    public void cancelFine(Fine fine, Human human){
        if(!human.getUserRole().equals(UserRole.POLICE)){
            throw new IllegalArgumentException("Gjoba mund te hiqet vetem nga nje polic");
        }
        if(fine.getFineStatus().equals(FineStatus.PAID)){
            throw new IllegalArgumentException("Gjoba nuk mund te anullohet me, eshte already paid.");
        }
        fine.setFineStatus(FineStatus.CANCELLED);
        fineRepo.update(fine);
    }

    public void printAllFines(){
        List<Fine> fines = fineRepo.findAllFines();

        for(Fine f:fines){
            System.out.println("Fine ID: " +f.getId() +
                    "Description: "+f.getDescription() +
                    "Status: " + f.getFineStatus());
        }
    }

    public List<Fine> finesByCitizen(Citizen citizen){
        List<Fine> fines = fineRepo.findAllFines().stream()
                .filter(q -> q.getVehicle().getCitizen().equals(citizen))
                .toList();
        return fines;

    }

    public List<Fine> finesByCitizenId(Long Id){
        return fineRepo.findByCitizenId(Id);
    }

    public List<Fine> finesByPlateNumber(String targa){
        List<Fine> gjobatEMakines = fineRepo.findAllFines().stream()
                .filter(f -> f.getVehicle().getPlate().equals(targa))
                .toList();
        return gjobatEMakines;
    }

    public void changeFineDescription(Fine fine, String description){
        fine.setDescription(description);
        fineRepo.update(fine);
    }

    public Fine read(Long Id){
        return fineRepo.read(Id);
    }

    public void update(Fine fine){
        fineRepo.update(fine);
    }
}
