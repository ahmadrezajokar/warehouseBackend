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
public class LockModel {

    @JsonProperty(value = "id")
    private long id;

    @JsonProperty(value = "lock_tab")
    private boolean lockTab;

    @JsonProperty(value = "lock_tab_iron")
    private boolean lockTabIron;

    private Set<NumBy> users = new HashSet<>();

}
