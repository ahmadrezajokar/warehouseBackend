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
public class StirrupModel  implements Serializable {

    @JsonProperty(value = "id")
    private Long id;

    @JsonProperty(value = "Two_chak_bullet_bowl_nut")
    private boolean TwoChakBulletBowlNut;

    @JsonProperty(value = "Spindle_shaft_barbed_washer")
    private boolean SpindleShaftBarbedWasher;

    @JsonProperty(value = "Rail_shot")
    private boolean RailShot;

    @JsonProperty(value = "ring_nut")
    private boolean ringNut;

    @JsonProperty(value = "Big_bowl")
    private boolean BigBowl;

    @JsonProperty(value = "Right_stirrup_toe")
    private boolean RightStirrupToe;

    @JsonProperty(value = "Left_stirrup_claw")
    private boolean LeftStirrupClaw;

    @JsonProperty(value = "create_at")
    private LocalDateTime create;

    @JsonProperty(value = "update_at")
    private LocalDateTime update;


    @JsonProperty(value = "users")
    private Set<NumBy> users = new HashSet<>();
}
