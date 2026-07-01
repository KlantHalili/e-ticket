package org.internship.Services;

import org.internship.Entities.Citizen;
import org.internship.Entities.Fine;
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
}
