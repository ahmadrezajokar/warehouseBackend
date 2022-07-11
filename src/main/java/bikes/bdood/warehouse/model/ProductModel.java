package bikes.bdood.warehouse.model;

import bikes.bdood.warehouse.entity.Category;
import bikes.bdood.warehouse.entity.NumBy;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductModel {

    @JsonProperty(value = "id")
    private long id;


    @JsonProperty(value = "name")
    private String name;

    @JsonProperty(value = "aBoolean")
    private boolean aBoolean;

    @JsonProperty(value = "categories")
    private Set<Category> categories = new HashSet<>();
}

