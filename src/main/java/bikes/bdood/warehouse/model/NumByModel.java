package bikes.bdood.warehouse.model;


import bikes.bdood.warehouse.entity.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.Column;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NumByModel implements Serializable {

    @JsonProperty(value = "id")
    private Long id;
    @JsonProperty(value = "numberBy")
    private String numberBy;
    @JsonProperty(value = "categories")
    private List<Category> categories ;

    @CreationTimestamp
    @JsonProperty(value = "create_at")
    private LocalDateTime create;
    @UpdateTimestamp
    @JsonProperty(value = "update_at")
    private LocalDateTime update;

}
