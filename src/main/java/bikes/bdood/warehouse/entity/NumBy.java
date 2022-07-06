package bikes.bdood.warehouse.entity;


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
public class NumBy {


    @Id
    @GeneratedValue()
    private Long id;

    @Column(name = "db_number_by")
    private Long numberBy;


    @ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.MERGE
            })
    @JoinTable(
            name = "NumBy_Lock",
            joinColumns = @JoinColumn(name = "NumBy_id"),
            inverseJoinColumns = @JoinColumn(name = "Lock_id")
    )
    private Set<Lock> locks = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.MERGE
            })
    @JoinTable(
            name = "NumBy_Front_Wheel",
            joinColumns = @JoinColumn(name = "NumBy_id"),
            inverseJoinColumns = @JoinColumn(name = "FrontWheel_id")
    )
    private Set<FrontWheel> frontWheels = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.MERGE
            })
    @JoinTable(
            name = "NumBy_Command",
            joinColumns = @JoinColumn(name = "NumBy_id"),
            inverseJoinColumns = @JoinColumn(name = "Command_id")
    )
    private Set<Command> commands = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.MERGE
            })
    @JoinTable(
            name = "NumBy_Body",
            joinColumns = @JoinColumn(name = "NumBy_id"),
            inverseJoinColumns = @JoinColumn(name = "Body_id")
    )
    private Set<Body> bodies = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.MERGE
            })
    @JoinTable(
            name = "NumBy_Back_Wheel",
            joinColumns = @JoinColumn(name = "NumBy_id"),
            inverseJoinColumns = @JoinColumn(name = "BackWheel_id")
    )
    private Set<BackWheel> backWheels = new HashSet<>();



    @CreationTimestamp
    @Column(name = "create_at")
    private LocalDateTime create;

    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime update;

}
