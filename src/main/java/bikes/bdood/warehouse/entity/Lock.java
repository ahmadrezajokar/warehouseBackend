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

    @Column(name = "lock_tab")
    private boolean lockTab;

    @Column(name = "lock_tab_iron")
    private boolean lockTabIron;

    @ManyToMany(
            fetch = FetchType.LAZY,
            mappedBy = "locks"
    )
    private Set<NumBy> users = new HashSet<>();
}
