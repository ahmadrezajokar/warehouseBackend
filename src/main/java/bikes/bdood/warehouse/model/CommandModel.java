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

    @JsonProperty(value = "front_brake_wire")
    private boolean frontBrakeWire;

    @JsonProperty(value = "rear_brake_wire")
    private boolean rearBrakeWire;

    @JsonProperty(value = "right_brake_lining")
    private boolean rightBrakeLining;

    @JsonProperty(value = "left_brake_lining")
    private boolean leftBrakeLining;

    @CreationTimestamp
    @JsonProperty(value = "create_at")
    private LocalDateTime create;
    @UpdateTimestamp
    @JsonProperty(value = "update_at")
    private LocalDateTime update;
    private Set<NumBy> users = new HashSet<>();

}
