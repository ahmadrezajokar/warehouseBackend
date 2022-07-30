package bikes.bdood.warehouse.model;

import bikes.bdood.warehouse.entity.Bikes;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoleModel implements Serializable {

    @JsonProperty(value = "id")
    private Long id;
    @JsonProperty(value = "name")
    private String name;

}