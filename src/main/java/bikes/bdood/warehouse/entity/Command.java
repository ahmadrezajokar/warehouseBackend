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

    @Column(name = "command")
    private boolean command;

    @Column(name = "handle_rubber")
    private boolean handleRubber;
    @Column(name = "alarm")
    private boolean alarm;
    @Column(name = "Steering_mechanism")
    private boolean SteeringMechanism;
    @Column(name = "Order_barcode")
    private boolean OrderBarcode;
    @Column(name = "Command_bar_code_shield")
    private boolean CommandBarCodeShield;
    @Column(name = "Command_barcode_rivet")
    private boolean CommandBarcodeRivet;
    @Column(name = "Cathy_pin")
    private boolean CathyPin;
    @Column(name = "Brake_wire_adjustment_screw")
    private boolean BrakeWireAdjustmentScrew;
    @Column(name = "Catty_installation_screw")
    private boolean CattyInstallationScrew;
    @Column(name = "Steering_wheel_holder")
    private boolean SteeringWheelHolder;
    @Column(name = "Steering_wheel_retaining_screw")
    private boolean SteeringWheelRetainingScrew;
    @Column(name = "steering_wheel_spacer")
    private boolean steeringWheelSpacer;

    @CreationTimestamp
    @Column(name = "create_at")
    private LocalDateTime create;

    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime update;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "commands")
    private Set<NumBy> users = new HashSet<>();
}
