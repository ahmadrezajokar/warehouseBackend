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
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FrontWheel {


    @Id
    @GeneratedValue
    private long id;

    @Column(name = "front_brake_return_spring")
    private boolean frontBrakeReturnSpring;

    @Column(name = "front_brake_return_spring_cover")
    private boolean frontBrakeReturnSpringCover;

    @Column(name = "front_brake_wire_pin")
    private boolean frontBrakeWirePin;

    @Column(name = "upper_front_fender_base")
    private boolean upperFrontFenderBase;


    @ManyToMany(
            fetch = FetchType.LAZY,
            mappedBy = "frontWheels"
    )
    private Set<NumBy> users = new HashSet<>();
}
