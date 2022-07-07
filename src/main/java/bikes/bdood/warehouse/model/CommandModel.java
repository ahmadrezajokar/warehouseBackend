package bikes.bdood.warehouse.model;

import bikes.bdood.warehouse.entity.NumBy;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CommandModel implements Serializable {


    @JsonProperty(value = "id")
    private long id;

    @JsonProperty(value = "command")
    private boolean command;

    @JsonProperty(value = "handle_rubber")
    private boolean handleRubber;
    @JsonProperty(value = "alarm")
    private boolean alarm;
    @JsonProperty(value = "Steering_mechanism")
    private boolean SteeringMechanism;
    @JsonProperty(value = "Order_barcode")
    private boolean OrderBarcode;
    @JsonProperty(value = "Command_bar_code_shield")
    private boolean CommandBarCodeShield;
    @JsonProperty(value = "Command_barcode_rivet")
    private boolean CommandBarcodeRivet;
    @JsonProperty(value = "Cathy_pin")
    private boolean CathyPin;
    @JsonProperty(value = "Brake_wire_adjustment_screw")
    private boolean BrakeWireAdjustmentScrew;
    @JsonProperty(value = "Catty_installation_screw")
    private boolean CattyInstallationScrew;
    @JsonProperty(value = "Steering_wheel_holder")
    private boolean SteeringWheelHolder;
    @JsonProperty(value = "Steering_wheel_retaining_screw")
    private boolean SteeringWheelRetainingScrew;
    @JsonProperty(value = "steering_wheel_spacer")
    private boolean steeringWheelSpacer;


    @JsonProperty(value = "create_at")
    private LocalDateTime create;


    @JsonProperty(value = "update_at")
    private LocalDateTime update;

    @JsonProperty(value = "users")
    private Set<NumBy> users = new HashSet<>();

}
