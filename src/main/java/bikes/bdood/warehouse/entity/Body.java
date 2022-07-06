package bikes.bdood.warehouse.entity;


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

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Body {

    @Id
    @GeneratedValue
    private long id;

    @Column(name = "two_front_branches")
    private boolean twoFrontBranches;

    @Column(name = "basket")
    private boolean Basket;

    @Column(name = "the_front_bright")
    private boolean theFrontBright;

    @Column(name = "full_saddle")
    private boolean fullSaddle;


    @CreationTimestamp
    @Column(name = "create_at")
    private LocalDateTime create;

    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime update;

    @ManyToMany(
            fetch = FetchType.LAZY,
            mappedBy = "bodies"
    )
    private Set<NumBy> users = new HashSet<>();
}
