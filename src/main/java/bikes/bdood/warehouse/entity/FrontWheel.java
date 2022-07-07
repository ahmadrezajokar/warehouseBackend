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
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FrontWheel {


    @Id
    @GeneratedValue
    private long id;

    @Column(name = "front_rim_door")
    private boolean frontRimDoor;

    @Column(name = "brake_pad")
    private boolean brakePad;

    @Column(name = "Front_brake_pad_spring")
    private boolean FrontBrakePadSpring;

    @Column(name = "Front_brake_lever")
    private boolean FrontBrakeLever;

    @Column(name = "Front_brake_lever_adjustment_screw")
    private boolean FrontBrakeLeverAdjustmentScrew;

    @Column(name = "thousand_spikes_front_brake")
    private boolean ThousandSpikesFrontBrake;

    @Column(name = "Front_wheel_hub_shaft")
    private boolean FrontWheelHubShaft;

    @Column(name = "Front_rear_wheel_bearings")
    private boolean FrontRearWheelBearings;

    @Column(name = "BreathingNut1")
    private boolean BreathingNut1;

    @Column(name = "BreathingNut2")
    private boolean BreathingNut2;

    @Column(name = "Front_wheel_nut")
    private boolean FrontWheelNut;

    @Column(name = "Barbed_washer")
    private boolean BarbedWasher;

    @Column(name = "Front_wheel")
    private boolean FrontWheel;

    @Column(name = "flat_washer")
    private boolean FlatWasher;

    @Column(name = "Front_fender")
    private boolean FrontFender;

    @Column(name = "mounting_bolt")
    private boolean MountingBolt;

    @Column(name = "front_brake")
    private boolean Front_Brake;

    @Column(name = "gear_cable")
    private boolean GearCable;

    @CreationTimestamp
    @Column(name = "create_at")
    private LocalDateTime create;

    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime update;

    @ManyToMany(
            fetch = FetchType.LAZY,
            mappedBy = "frontWheels"
    )
    private Set<NumBy> users = new HashSet<>();
}
