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
public class BackWheel {


    @Id
    @GeneratedValue
    private long id;


    @Column(name = "Rear_brake_pad_mounting")
    private boolean RearBrakePadMounting;
    @Column(name = "Rear_brake_pad_spring")
    private boolean RearBrakepadspring;
    @Column(name = "Rear_brake_lever_pin")
    private boolean RearBrakeLeverPin;
    @Column(name = "Rear_brake_lever_retaining_nut")
    private boolean RearBrakeLeverRetainingNut;
    @Column(name = "Rear_wheel_rim")
    private boolean RearWheelRim;
    @Column(name = "Rear_wheel_brake_cup")
    private boolean RearWheelBrakeCup;
    @Column(name = "Rear_wheel_hub_shaft")
    private boolean RearWheelHubShaft;
    @Column(name = "Rear_breather_nut")
    private boolean RearBreatherNut;
    @Column(name = "Vertebra_behind_left_breather_vertebra")
    private boolean VertebraBehindLeftBreatherVertebra;
    @Column(name = "Vertebra_behind_right_breathing_vertebra")
    private boolean VertebraBehindRightBreathingVertebra;
    @Column(name = "Rear_solar")
    private boolean RearSolar;
    @Column(name = "Chain_tensioner")
    private boolean ChainTensioner;
    @Column(name = "Rear_wire_harness")
    private boolean RearWireHarness;
    @Column(name = "Chain_adjustment_screw")
    private boolean ChainAdjustmentScrew;
    @Column(name = "hain_adjustment_nut")
    private boolean HainAdjustmentNut;
    @Column(name = "Rear_brake_nut_and_washer")
    private boolean RearBrakeNutWasher;
    @Column(name = "Rear_brake_wire_lever_bolt")
    private boolean RearBrakeWireLeverBolt;
    @Column(name = "Rear_brake_return_spring")
    private boolean RearBrakeReturnSpring;
    @Column(name = "rear_wheel_nut")
    private boolean rearWheelNut;
    @Column(name = "Bulk_rear_brake_wire_cover")
    private boolean BulkRearBrakeWireCover;

    @CreationTimestamp
    @Column(name = "create_at")
    private LocalDateTime create;

    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime update;


    @ManyToMany(
            fetch = FetchType.LAZY,
            mappedBy = "backWheels"
    )
    private Set<NumBy> users = new HashSet<>();
}
