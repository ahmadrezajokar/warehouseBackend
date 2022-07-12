package bikes.bdood.warehouse.model;


import bikes.bdood.warehouse.entity.Bikes;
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
import java.util.List;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BackWheelModel implements Serializable {

    @JsonProperty(value = "id")
    private Long id;
    @JsonProperty(value = "name")
    private String name;
    @JsonProperty(value = "aBoolean")
    private Boolean aBoolean;
    @JsonProperty(value = "bikesId")
    private Long bikesId;
    @JsonProperty(value = "create_at")
    private LocalDateTime create;
    @JsonProperty(value = "update_at")
    private LocalDateTime update;
    @JsonProperty(value = "users")
    private Bikes users ;
}
