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
public class Saddle {

    @Id
    @GeneratedValue
    private Long id;

    @Column(name = "Saddle_grip_holder")
    private boolean SaddleGripHolder;
    @Column(name = "saddle_chassis")
    private boolean saddleChassis;
    @Column(name = "saddle_nut")
    private boolean saddlenut;
    @Column(name = "saddle_bolt")
    private boolean saddleBolt;
    @Column(name = "Internal_saddle_clamp_holder")
    private boolean InternalSaddleClampHolder;
    @Column(name = "External_saddle_clamp_holder")
    private boolean ExternalSaddleClampHolder;
    @Column(name = "Saddle_bar_holder")
    private boolean SaddleBarHolder;
    @Column(name = "Saddle_bar_slider")
    private boolean SaddleBarSlider;
    @Column(name = "Saddle_lock_body")
    private boolean SaddleLockBody;
    @Column(name = "Saddle_lock_handle")
    private boolean SaddleLockHandle;
    @Column(name = "Saddle_lock_body_bolt")
    private boolean SaddleLockBodyBolt;
    @Column(name = "Saddle_lock_body_nut")
    private boolean SaddleLockBodyNut;
    @Column(name = "Saddle_lock_knob_spacer")
    private boolean SaddleLockknobspacer;
    @Column(name = "Allen_screw")
    private boolean AllenScrew;
    @Column(name = "Saddle_lock_handle_pin")
    private boolean SaddleLockHandlePin;
    @Column(name = "Saddle_stiffener")
    private boolean SaddleStiffener;


    @CreationTimestamp
    @Column(name = "create_at")
    private LocalDateTime create;

    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime update;


    @ManyToMany(
            fetch = FetchType.LAZY,
            mappedBy = "saddles"
    )
    private Set<NumBy> users = new HashSet<>();
}
