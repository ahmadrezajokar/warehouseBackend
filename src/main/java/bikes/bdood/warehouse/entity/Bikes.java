package bikes.bdood.warehouse.entity;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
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
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "numberBikes")
public class Bikes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long numberBikes;

    private String chassisNumber;

    @OneToMany(mappedBy = "bikes")
    private Set<Documents> documents = new HashSet<>();

    @OneToMany(mappedBy = "bikes")
    private Set<Lock> locks = new HashSet<>();

    @OneToMany(mappedBy = "bikes")
    private Set<FrontWheel> frontWheels = new HashSet<>();

    @OneToMany(mappedBy = "bikes")
    private Set<Command> commands = new HashSet<>();

    @OneToMany(mappedBy = "bikes")
    private Set<Body> bodies = new HashSet<>();

    @OneToMany(mappedBy = "bikes")
    private Set<BackWheel> backWheels = new HashSet<>();

    @OneToMany(mappedBy = "bikes")
    private Set<Stirrup> stirrups = new HashSet<>();

    @OneToMany(mappedBy = "bikes")
    private Set<Saddle> saddles = new HashSet<>();

    @ManyToOne(fetch = FetchType.EAGER)
    private Users users;

    @CreationTimestamp
    @Column(name = "create_at")
    private LocalDateTime create;

    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime update;

}