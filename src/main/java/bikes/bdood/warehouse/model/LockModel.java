package bikes.bdood.warehouse.model;

import bikes.bdood.warehouse.entity.Bikes;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LockModel implements Serializable {

    @JsonProperty(value = "id")
    private Long id;
    @JsonProperty(value = "name")
    private String name;
    @JsonProperty(value = "anInt")
    private int anInt;
    @JsonProperty(value = "click")
    private Boolean click = false;
    @JsonProperty(value = "create_at")
    private LocalDateTime create;
    @JsonProperty(value = "update_at")
    private LocalDateTime update;
    @JsonProperty(value = "bikes")
    private Bikes bikes;

}
