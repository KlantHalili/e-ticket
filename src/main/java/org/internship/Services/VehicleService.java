package org.internship.Services;

import org.internship.Entities.Citizen;
import org.internship.Entities.Fine;
import org.internship.Entities.Vehicle;
import org.internship.Enums.FineStatus;
import org.internship.Repositories.CitizenRepo;
import org.internship.Repositories.FineRepo;
import org.internship.Repositories.VehicleRepo;

import java.util.ArrayList;
import java.util.List;

public class VehicleService {
    private CitizenRepo citizenRepo;
    private VehicleRepo vehicleRepo;
    private FineRepo fineRepo;

    public VehicleService(){
        this.citizenRepo = new CitizenRepo();
        this.vehicleRepo = new VehicleRepo();
        this.fineRepo = new FineRepo();
    }

    public void addCarToCitizen(Citizen citizen, Vehicle vehicle){
        if(vehicle.getCitizen()!=null){
            throw new IllegalArgumentException("Makina i perket already nje owneri");
        }
        citizen.addVehicle(vehicle);
        citizenRepo.update(citizen);
        vehicleRepo.update(vehicle);
    }

    public void addCarToCitizen(Long citizenId, Vehicle vehicle){
        if(vehicle.getCitizen()!=null){
            throw new IllegalArgumentException("Makina i perket already nje owneri");
        }
        Citizen citizen = citizenRepo.read(citizenId);
        if(citizen == null){
            throw new IllegalArgumentException("The citizen doesn't exist");
        }
        citizen.addVehicle(vehicle);
        citizenRepo.update(citizen);
        vehicleRepo.update(vehicle);
    }

    public void removeCarFromCitizen(Citizen citizen, Vehicle vehicle){
        if (vehicle.getCitizen()==null){
            throw new IllegalArgumentException("Makina nuk ka nje owner");
        }
        citizen.getMakina().remove(vehicle);
        vehicle.setCitizen(null);
        citizenRepo.update(citizen);
        vehicleRepo.update(vehicle);
    }

    public void printFinesByPlate(String carPlate){
        FineService fineService = new FineService();
        for(Fine f: fineService.finesByPlateNumber(carPlate)){
            System.out.println("Gjoba me ID "+f.getId()+
                    "Vendosur nga efektivi: "+f.getPolice().getLastName()+
                    "Me shumen: "+f.getFineAmount()+
                    "Ne makinen e pronarit: "+f.getVehicle().getCitizen().getLastName());
        }
    }

    public void delete(Long Id){
        vehicleRepo.delete(Id);
    }

    public void printUnpaidFinesByPlate(String carPlate){
        FineService fineService = new FineService();
        List<Fine> unpaidFines = fineService.finesByPlateNumber(carPlate).stream()
                .filter(f-> f.getFineStatus().equals(FineStatus.CONFIRMED))
                .toList();
        if(unpaidFines.isEmpty()){
            System.out.println("Nuk ka gjoba te papaguara per kete makine.");
        }
        for(Fine f: unpaidFines){
            System.out.println("Gjoba me ID "+f.getId()+
                    "Vendosur nga efektivi: "+f.getPolice().getLastName()+
                    "Me shumen: "+f.getFineAmount()+
                    "Ne makinen e pronarit: "+f.getVehicle().getCitizen().getLastName());
        }
    }
}
