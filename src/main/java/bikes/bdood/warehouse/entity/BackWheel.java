package bikes.bdood.warehouse.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BackWheel {


    @Id
    @GeneratedValue
    private long id;

    @ManyToMany(
            fetch = FetchType.LAZY,
            mappedBy = "backWheels"
    )
    private Set<NumBy> users = new HashSet<>();
}
