package bikes.bdood.warehouse.model;


import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.entity.Product;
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
public class CategoryModel {

    @Id
    @GeneratedValue
    private long id;

    @JsonProperty(value = "name")
    private String name;

    @JsonProperty(value = "products")
    private Set<Product> products = new HashSet<>() ;




}
