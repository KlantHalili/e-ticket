package org.internship.Entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.internship.Enums.UserRole;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Citizens")
@Getter
@Setter
public class Citizen extends Human {

    @Column(name = "Passport_number", length = 50, nullable = false, unique = true)
    private Long passportId;

    @OneToMany(mappedBy = "citizen")
    private List<Vehicle> makina;

    @OneToMany(mappedBy = "citizen")
    private List<Payment> pagesa;

    public Citizen(){};

    public Citizen(Long passportId){
        super.setUserRole(UserRole.CITIZEN);
        this.passportId = passportId;
        this.makina = new ArrayList<>();
        this.pagesa = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle){
        this.makina.add(vehicle);
        vehicle.setCitizen(this);
    }


}
