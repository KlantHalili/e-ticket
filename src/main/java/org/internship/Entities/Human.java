package org.internship.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.internship.Enums.UserRole;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "Humans")
@Getter
@Setter
@Inheritance(strategy = InheritanceType.JOINED)
public class Human {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(name = "firstName", length = 50, nullable = false)
    private String firstName;

    @Column(name = "lastName", length = 50, nullable = false)
    private String lastName;

    @Column(name = "Date_of_birth", nullable = false)
    private LocalDate birthdate;

    @Column(name = "email", length = 50, nullable = false, unique = true)
    private String email;

    @Column(name = "phone", length = 50, nullable = false, unique = true)
    private String phoneNumber;

    @Column(name = "user_role", length = 50, nullable = false)
    private UserRole userRole;

    public Human(){};

    public Human(String firstName, String lastName, String birthdate, String email, String phoneNumber){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyyy");
        this.birthdate = LocalDate.parse(birthdate, formatter);
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.userRole = UserRole.GUEST;
    }
    public Human(String firstName, String lastName, LocalDate birthdate, String email, String phoneNumber){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyyy");
        this.birthdate = birthdate;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.userRole = UserRole.GUEST;
    }
}
