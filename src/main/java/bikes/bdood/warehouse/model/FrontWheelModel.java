package bikes.bdood.warehouse.model;


import bikes.bdood.warehouse.entity.NumBy;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FrontWheelModel {

    @JsonProperty(value = "id")
    private long id;

    @JsonProperty(value = "front_brake_return_spring")
    private boolean frontBrakeReturnSpring;

    @JsonProperty(value = "front_brake_return_spring_cover")
    private boolean frontBrakeReturnSpringCover;

    @JsonProperty(value = "front_brake_wire_pin")
    private boolean frontBrakeWirePin;

    @JsonProperty(value = "upper_front_fender_base")
    private boolean upperFrontFenderBase;

    @JsonProperty(value = "users")
    private Set<NumBy> users = new HashSet<>();
}
