package bikes.bdood.warehouse.model;

import bikes.bdood.warehouse.entity.NumBy;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LockModel implements Serializable {

    @JsonProperty(value = "id")
    private long id;

    @JsonProperty(value = "iron_cap_lock")
    private boolean ironCapLock;

    @JsonProperty(value = "Three_Hole_Right_Locking_Tab_Retainer")
    private boolean ThreeHoleRightLockingTabRetainer;

    @JsonProperty(value = "Two_hole_left_lock_tab_retainer")
    private boolean TwoHoleLeftLockTabRetainer;

    @JsonProperty(value = "users")
    private Set<NumBy> users = new HashSet<>();

}
