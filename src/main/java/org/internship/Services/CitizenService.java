package org.internship.Services;

import org.internship.Entities.Citizen;
import org.internship.Entities.Fine;
import org.internship.Entities.Human;
import org.internship.Entities.Police;
import org.internship.Enums.FineStatus;
import org.internship.Repositories.CitizenRepo;
import org.internship.Repositories.FineRepo;
import org.internship.Repositories.PaymentRepo;
import org.internship.Repositories.VehicleRepo;

import java.util.List;

public class CitizenService {
    private CitizenRepo citizenRepo;
    private VehicleRepo vehicleRepo;
    private FineRepo fineRepo;
    private PaymentRepo paymentRepo;

    public CitizenService(){
        this.citizenRepo = new CitizenRepo();
        this.vehicleRepo = new VehicleRepo();
        this.fineRepo = new FineRepo();
        this.paymentRepo = new PaymentRepo();
    }

    public void createCitizen(Citizen citizen){
        citizenRepo.create(citizen);
    }

    public void printCitizenFines(Citizen citizen){
        FineService fineService = new FineService();
        List<Fine> gjobat = fineService.finesByCitizen(citizen);
        for(Fine f:gjobat){
            System.out.println("Gjoba me ID "+f.getId()+
            "Vendosur nga efektivi: "+f.getPolice().getLastName()+
            "Me shumen: "+f.getFineAmount()+
                    "Ne makinen me targe: "+f.getVehicle().getPlate());
        }
    }

    public void printPaidFines(Long Id){
        FineService fineService = new FineService();
        List<Fine> gjobatePaguara = fineService.finesByCitizenId(Id).stream()
                .filter(f-> f.getFineStatus().equals(FineStatus.PAID))
                .toList();
        for(Fine f:gjobatePaguara){
            System.out.println("Gjoba me ID "+f.getId()+
                    "Vendosur nga efektivi: "+f.getPolice().getLastName()+
                    "Me shumen: "+f.getFineAmount()+
                    "Ne makinen me targe: "+f.getVehicle().getPlate());
        }
    }

    public Citizen read(Long Id){
        return citizenRepo.read(Id);
    }
    public void createCitizen(Human human, Long PassportId) {
        Citizen citizen = new Citizen(PassportId);
        citizen.setFirstName(human.getFirstName());
        citizen.setLastName(human.getLastName());
        citizen.setBirthdate(human.getBirthdate());
        citizen.setEmail(human.getEmail());
        citizen.setPhoneNumber(human.getPhoneNumber());
        citizenRepo.create(citizen);
    }
}
