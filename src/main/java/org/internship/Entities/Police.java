package org.internship.Entities;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.internship.Enums.UserRole;

import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
@Table(name = "Police_Officers")
public class Police extends Human{

    @Column(name = "badge_number", length = 50, nullable = false, unique = true)
    private Long badge;

    @OneToMany(mappedBy = "police")
    private List<Fine> gjobat;

    public Police(){};
    public Police(Long badge){
        super.setUserRole(UserRole.POLICE);
        this.badge = badge;
        this.gjobat = new ArrayList<>();
    }
}
