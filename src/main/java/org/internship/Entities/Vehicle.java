package org.internship.Entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.internship.Enums.FineStatus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="Makinat")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(name = "Targa", nullable = false, unique = true)
    private String plate;

    @Column(name = "Brand", nullable = false)
    private String brand;

    @Column(name = "production_year", nullable = false)
    private LocalDate productionYear;

    @Column(name = "Color", length = 50)
    private String color;

    @ManyToOne
    @JoinColumn(name = "citizen_id")
    private Citizen citizen;

    @OneToMany(mappedBy = "vehicle")
    private List<Fine> gjobatMakines;

    public Vehicle(){};

    public Vehicle(String targa, String brand, String vitiProdhimit, String color){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyyy");
        this.productionYear = LocalDate.parse(vitiProdhimit, formatter);
        this.brand = brand;
        this.plate = targa;
        this.gjobatMakines = new ArrayList<>();
        this.color = color;
    }
    public Vehicle(String targa, String brand, LocalDate productionYear, String color) {
        this.productionYear = productionYear;
        this.brand = brand;
        this.plate = targa;
        this.gjobatMakines = new ArrayList<>();
        this.color = color;
    }

    public void addFine(Fine fine){
        this.gjobatMakines.add(fine);
        fine.setFineStatus(FineStatus.CONFIRMED);
    }

    public List<Fine> gjobatEPapaguara(){
        ArrayList<Fine> gjobat = new ArrayList<>();
        for (Fine f:this.gjobatMakines){
            if(f.getFineStatus().equals(FineStatus.CONFIRMED)){
                gjobat.add(f);
            }
        }
        return gjobat;
    }
}
