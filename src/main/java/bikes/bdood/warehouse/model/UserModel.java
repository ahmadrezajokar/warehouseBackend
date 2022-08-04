package bikes.bdood.warehouse.model;


import bikes.bdood.warehouse.entity.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserModel implements Serializable {

    @JsonProperty(value = "id")
    private Long id;
    @JsonProperty(value = "name")
    private String name;
    @JsonProperty(value = "lastName")
    private String lastName;
    @JsonProperty(value = "codeMili")
    private String codeMili;
    @JsonProperty(value = "phone")
    private String phone;
    @JsonProperty(value = "iEMI")
    private String iEMI;
    @JsonProperty(value = "password")
    private String password;
    @JsonProperty(value = "numberSaveBikes")
    private int numberSaveBikes;
    @JsonProperty(value = "roles")
    private Collection<Roles> roles = new ArrayList<>();
    @JsonProperty(value = "bikes")
    public Set<Bikes> bikes = new HashSet<>();
}
