package bikes.bdood.warehouse.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.procedure.spi.ParameterRegistrationImplementor;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Lock {

    @Id
    @GeneratedValue
    private long id;


    @Column(name = "iron_cap_lock")
    private boolean ironCapLock;

    @Column(name = "Three_Hole_Right_Locking_Tab_Retainer")
    private boolean ThreeHoleRightLockingTabRetainer;

    @Column(name = "Two_hole_left_lock_tab_retainer")
    private boolean TwoHoleLeftLockTabRetainer;

    @ManyToMany(
            fetch = FetchType.LAZY,
            mappedBy = "locks"
    )
    private Set<NumBy> users = new HashSet<>();
}
