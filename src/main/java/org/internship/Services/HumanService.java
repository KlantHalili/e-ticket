package org.internship.Services;

import org.internship.Entities.Citizen;
import org.internship.Entities.Human;
import org.internship.Entities.Police;
import org.internship.Enums.UserRole;
import org.internship.Repositories.CitizenRepo;
import org.internship.Repositories.HumanRepo;
import org.internship.Repositories.PoliceRepo;

public class HumanService {
    private HumanRepo humanRepo;
    private PoliceRepo policeRepo;
    private CitizenRepo citizenRepo;

    public HumanService(){
        this.humanRepo = new HumanRepo();
        this.citizenRepo = new CitizenRepo();
        this.policeRepo = new PoliceRepo();
    }

    public void createHuman(Human human){
        Human human1 = humanRepo.read(human.getId());
        if(human1!=null){
            throw new IllegalArgumentException("Njeriu ekziston already ne database.");
        }
        humanRepo.create(human);
    }

    public void createPolice(Human human, Long badgeNo) {
        Police police = new Police(badgeNo);
        police.setFirstName(human.getFirstName());
        police.setLastName(human.getLastName());
        police.setBirthdate(human.getBirthdate());
        police.setEmail(human.getEmail());
        police.setPhoneNumber(human.getPhoneNumber());
        policeRepo.create(police);
    }

    public void createPolice(Police police){
        Police police1 = policeRepo.findPoliceByBadgeNumber(police.getBadge());
        if(police1!=null){
            throw new IllegalArgumentException("Polici eshte already ne database");
        }
        policeRepo.create(police);
    }

    public void createCitizen(Citizen citizen){
        Citizen citizen1 = citizenRepo.findCitizenByPassport(citizen.getPassportId());
        if(citizen1!=null){
            throw new IllegalArgumentException("Qytetari eshte already ne database");
        }
        citizenRepo.create(citizen);
    }

    public Human read(Long Id){
        return humanRepo.read(Id);
    }

}
