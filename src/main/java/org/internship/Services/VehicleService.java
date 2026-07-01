package org.internship.Services;

import org.internship.Entities.Citizen;
import org.internship.Entities.Fine;
import org.internship.Entities.Vehicle;
import org.internship.Repositories.CitizenRepo;
import org.internship.Repositories.FineRepo;
import org.internship.Repositories.VehicleRepo;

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
}
