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

    @Column(name = "Short_trunk_frame_screw")
    private boolean ShortTrunkFrameScrew;
    @Column(name = "Long_trunk_frame_screw")
    private boolean LongTrunkFrameScrew;
    @Column(name = "Automatic_screw_trunk_frame")
    private boolean AutomaticScrewTrunkFrame;
    @Column(name = "Chain_frame_bolt")
    private boolean ChainFrameBolt;
    @Column(name = "Frame_flat_washer")
    private boolean FrameFlatWasher;
    @Column(name = "Wide_chain_frame_screw")
    private boolean WideChainFrameScrew;
    @Column(name = "rear_fender")
    private boolean rearFender;
    @Column(name = "RearFenderFlare")
    private boolean RearFenderFlare;
    @Column(name = "Rear_fender_upper")
    private boolean RearFenderUpper;
    @Column(name = "Rivet")
    private boolean Rivet;
    @Column(name = "Fender_washer")
    private boolean FenderWasher;
    @Column(name = "Fender_bolt")
    private boolean FenderBolt;
    @Column(name = "Rear_fender_without_shade")
    private boolean RearFenderWithoutShade;
    @Column(name = "Remove front fork")
    private boolean RemoveFrontFork;
    @Column(name = "Washer_nut_plug_installation")
    private boolean WasherNutPlugInstallation;
    @Column(name = "Plug|_mounting_nut")
    private boolean PlugMountingNut;
    @Column(name = "plug_washer")
    private boolean plugWasher;
    @Column(name = "Forked rail bullet")
    private boolean ForkedRailBullet;
    @Column(name = "basket_screw")
    private boolean basketScrew;
    @Column(name = "Basket_flat_washer")
    private boolean BasketFlatWasher;
    @Column(name = " Basket_spring_washer")
    private boolean BasketSpringwasher;

    @CreationTimestamp
    @Column(name = "create_at")
    private LocalDateTime create;

    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime update;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "bodies")
    private Set<NumBy> users = new HashSet<>();
}
