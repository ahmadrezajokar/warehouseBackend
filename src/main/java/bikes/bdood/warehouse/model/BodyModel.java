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
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BodyModel {

    @JsonProperty("id")
    private long id;

    @JsonProperty(value = "two_front_branches")
    private boolean twoFrontBranches;

    @JsonProperty(value = "basket")
    private boolean Basket;

    @JsonProperty(value = "the_front_bright")
    private boolean theFrontBright;

    @JsonProperty(value = "full_saddle")
    private boolean fullSaddle;

    @JsonProperty(value = "users")
    private Set<NumBy> users = new HashSet<>();

    @JsonProperty(value = "create_at")
    private LocalDateTime create;

    @JsonProperty(value = "update_at")
    private LocalDateTime update;
}
