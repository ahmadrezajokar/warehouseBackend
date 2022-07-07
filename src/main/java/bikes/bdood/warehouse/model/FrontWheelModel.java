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
public class FrontWheelModel implements Serializable {

    @JsonProperty(value = "id")
    private long id;

    @JsonProperty(value = "front_rim_door")
    private boolean frontRimDoor;

    @JsonProperty(value = "brake_pad")
    private boolean brakePad;

    @JsonProperty(value = "Front_brake_pad_spring")
    private boolean FrontBrakePadSpring;

    @JsonProperty(value = "Front_brake_lever")
    private boolean FrontBrakeLever;

    @JsonProperty(value = "Front_brake_lever_adjustment_screw")
    private boolean FrontBrakeLeverAdjustmentScrew;

    @JsonProperty(value = "thousand_spikes_front_brake")
    private boolean ThousandSpikesFrontBrake;

    @JsonProperty(value = "Front_wheel_hub_shaft")
    private boolean FrontWheelHubShaft;

    @JsonProperty(value = "Front_rear_wheel_bearings")
    private boolean FrontRearWheelBearings;

    @JsonProperty(value = "BreathingNut1")
    private boolean BreathingNut1;

    @JsonProperty(value = "BreathingNut2")
    private boolean BreathingNut2;

    @JsonProperty(value = "Front_wheel_nut")
    private boolean FrontWheelNut;

    @JsonProperty(value = "Barbed_washer")
    private boolean BarbedWasher;

    @JsonProperty(value = "Front_wheel")
    private boolean FrontWheel;

    @JsonProperty(value = "flat_washer")
    private boolean FlatWasher;

    @JsonProperty(value = "Front_fender")
    private boolean FrontFender;

    @JsonProperty(value = "mounting_bolt")
    private boolean MountingBolt;

    @JsonProperty(value = "front_brake")
    private boolean Front_Brake;

    @JsonProperty(value = "gear_cable")
    private boolean GearCable;


    @JsonProperty(value = "create_at")
    private LocalDateTime create;


    @JsonProperty(value = "update_at")
    private LocalDateTime update;

    @JsonProperty(value = "users")
    private Set<NumBy> users = new HashSet<>();
}
