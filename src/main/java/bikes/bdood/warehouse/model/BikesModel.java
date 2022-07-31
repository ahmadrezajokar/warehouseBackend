package bikes.bdood.warehouse.model;


import bikes.bdood.warehouse.entity.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.CascadeType;
import javax.persistence.FetchType;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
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
public class BikesModel implements Serializable {

    @JsonProperty(value = "id")
    private Long id;
    @JsonProperty(value = "numberBikes")
    private Long numberBikes;
    @JsonProperty(value = "chassisNumber")
    private String chassisNumber;
    @JsonProperty(value = "locks" )
    private Set<Lock> locks = new HashSet<>();
    @JsonProperty(value = "frontWheels" )
    private Set<FrontWheel> frontWheels = new HashSet<>();
    @JsonProperty(value = "commands" )
    private Set<Command> commands = new HashSet<>();
    @JsonProperty(value = "bodies" )
    private Set<Body> bodies ;
    @JsonProperty(value = "backWheels" )
    private Set<BackWheel> backWheels ;
    @JsonProperty(value = "stirrups" )
    private Set<Stirrup> stirrups = new HashSet<>();
    @JsonProperty(value = "saddles" )
    private Set<Saddle> saddles = new HashSet<>();
    @JsonProperty(value = "users")
    public Set<Users> users = new HashSet<>();
    @JsonProperty(value = "create_at")
    private LocalDateTime create;
    @JsonProperty(value = "update_at")
    private LocalDateTime update;
}
