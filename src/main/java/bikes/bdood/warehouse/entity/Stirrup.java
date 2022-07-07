package bikes.bdood.warehouse.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Stirrup {

    @Id
    @GeneratedValue
    private Long id;

    @Column(name = "Two_chak_bullet_bowl_nut")
    private boolean TwoChakBulletBowlNut;
    @Column(name = "Spindle_shaft_barbed_washer")
    private boolean SpindleShaftBarbedWasher;
    @Column(name = "Rail_shot")
    private boolean RailShot;
    @Column(name = "ring_nut")
    private boolean ringNut;
    @Column(name = "Big_bowl")
    private boolean BigBowl;
    @Column(name = "Right_stirrup_toe")
    private boolean RightStirrupToe;
    @Column(name = "Left_stirrup_claw")
    private boolean LeftStirrupClaw;

    @CreationTimestamp
    @Column(name = "create_at")
    private LocalDateTime create;

    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime update;


    @ManyToMany(
            fetch = FetchType.LAZY,
            mappedBy = "stirrups"
    )
    private Set<NumBy> users = new HashSet<>();
}
