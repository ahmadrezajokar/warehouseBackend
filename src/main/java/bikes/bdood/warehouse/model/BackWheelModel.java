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
public class BackWheelModel implements Serializable {

    @JsonProperty(value = "id")
    private long id;

    @JsonProperty(value = "Rear_brake_pad_mounting")
    private boolean RearBrakePadMounting;
    @JsonProperty(value = "Rear_brake_pad_spring")
    private boolean RearBrakepadspring;
    @JsonProperty(value = "Rear_brake_lever_pin")
    private boolean RearBrakeLeverPin;
    @JsonProperty(value = "Rear_brake_lever_retaining_nut")
    private boolean RearBrakeLeverRetainingNut;
    @JsonProperty(value = "Rear_wheel_rim")
    private boolean RearWheelRim;
    @JsonProperty(value = "Rear_wheel_brake_cup")
    private boolean RearWheelBrakeCup;
    @JsonProperty(value = "Rear_wheel_hub_shaft")
    private boolean RearWheelHubShaft;
    @JsonProperty(value = "Rear_breather_nut")
    private boolean RearBreatherNut;
    @JsonProperty(value = "Vertebra_behind_left_breather_vertebra")
    private boolean VertebraBehindLeftBreatherVertebra;
    @JsonProperty(value = "Vertebra_behind_right_breathing_vertebra")
    private boolean VertebraBehindRightBreathingVertebra;
    @JsonProperty(value = "Rear_solar")
    private boolean RearSolar;
    @JsonProperty(value = "Chain_tensioner")
    private boolean ChainTensioner;
    @JsonProperty(value = "Rear_wire_harness")
    private boolean RearWireHarness;
    @JsonProperty(value = "Chain_adjustment_screw")
    private boolean ChainAdjustmentScrew;
    @JsonProperty(value = "hain_adjustment_nut")
    private boolean HainAdjustmentNut;
    @JsonProperty(value = "Rear_brake_nut_and_washer")
    private boolean RearBrakeNutWasher;
    @JsonProperty(value = "Rear_brake_wire_lever_bolt")
    private boolean RearBrakeWireLeverBolt;
    @JsonProperty(value = "Rear_brake_return_spring")
    private boolean RearBrakeReturnSpring;
    @JsonProperty(value = "rear_wheel_nut")
    private boolean rearWheelNut;
    @JsonProperty(value = "Bulk_rear_brake_wire_cover")
    private boolean BulkRearBrakeWireCover;

    @JsonProperty(value = "create_at")
    private LocalDateTime create;

    @JsonProperty(value = "update_at")
    private LocalDateTime update;

    @JsonProperty(value = "users")
    private Set<NumBy> users = new HashSet<>();
}
