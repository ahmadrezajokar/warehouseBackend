package bikes.bdood.warehouse.entity;


import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import lombok.*;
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
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Bikes {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long numberBikes;

    private String chassisNumber;

    @OneToMany(mappedBy = "users",cascade = CascadeType.PERSIST,fetch = FetchType.LAZY)
    private Set<Documents> documents = new HashSet<>();
    @OneToMany(mappedBy = "users",cascade = CascadeType.PERSIST,fetch = FetchType.LAZY)
    private Set<Lock> locks = new HashSet<>();
    @OneToMany(mappedBy = "users",cascade = CascadeType.PERSIST,fetch = FetchType.LAZY)
    private Set<FrontWheel> frontWheels = new HashSet<>();
    @OneToMany(mappedBy = "users",cascade = CascadeType.PERSIST,fetch = FetchType.LAZY)
    private Set<Command> commands = new HashSet<>();
    @OneToMany(mappedBy = "users",cascade = CascadeType.PERSIST,fetch = FetchType.LAZY)
    private Set<Body> bodies = new HashSet<>();
    @OneToMany(mappedBy = "users",cascade = CascadeType.PERSIST,fetch = FetchType.LAZY)
    private Set<BackWheel> backWheels = new HashSet<>();
    @OneToMany(mappedBy = "users",cascade = CascadeType.PERSIST,fetch = FetchType.LAZY)
    private Set<Stirrup> stirrups = new HashSet<>();
    @OneToMany(mappedBy = "users",cascade = CascadeType.PERSIST,fetch = FetchType.LAZY)
    private Set<Saddle> saddles = new HashSet<>();
    @ManyToMany(mappedBy = "bikes",cascade = CascadeType.PERSIST,fetch = FetchType.EAGER)
    private Set<Users> users = new HashSet<>();

    @CreationTimestamp
    @Column(name = "create_at")
    private LocalDateTime create;

    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime update;

}
