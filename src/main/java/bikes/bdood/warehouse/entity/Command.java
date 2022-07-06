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
public class Command {

    @Id
    @GeneratedValue
    private long id;

    private boolean command;

    @Column(name = "front_brake_wire")
    private boolean frontBrakeWire;

    @Column(name = "rear_brake_wire")
    private boolean rearBrakeWire;

    @Column(name = "right_brake_lining")
    private boolean rightBrakeLining;

    @Column(name = "left_brake_lining")
    private boolean leftBrakeLining;

    @CreationTimestamp
    @Column(name = "create_at")
    private LocalDateTime create;

    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime update;

    @ManyToMany(
            fetch = FetchType.LAZY,
            mappedBy = "commands"
    )
    private Set<NumBy> users = new HashSet<>();
}
