package bikes.bdood.warehouse.model;


import bikes.bdood.warehouse.entity.NumBy;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BodyModel implements Serializable {

    @JsonProperty("id")
    private long id;

    @JsonProperty(value = "Short_trunk_frame_screw")
    private boolean ShortTrunkFrameScrew;
    @JsonProperty(value = "Long_trunk_frame_screw")
    private boolean LongTrunkFrameScrew;
    @JsonProperty(value = "Automatic_screw_trunk_frame")
    private boolean AutomaticScrewTrunkFrame;
    @JsonProperty(value = "Chain_frame_bolt")
    private boolean ChainFrameBolt;
    @JsonProperty(value = "Frame_flat_washer")
    private boolean FrameFlatWasher;
    @JsonProperty(value = "Wide_chain_frame_screw")
    private boolean WideChainFrameScrew;
    @JsonProperty(value = "rear_fender")
    private boolean rearFender;
    @JsonProperty(value = "RearFenderFlare")
    private boolean RearFenderFlare;
    @JsonProperty(value = "Rear_fender_upper")
    private boolean RearFenderUpper;
    @JsonProperty(value = "Rivet")
    private boolean Rivet;
    @JsonProperty(value = "Fender_washer")
    private boolean FenderWasher;
    @JsonProperty(value = "Fender_bolt")
    private boolean FenderBolt;
    @JsonProperty(value = "Rear_fender_without_shade")
    private boolean RearFenderWithoutShade;
    @JsonProperty(value = "Remove front fork")
    private boolean RemoveFrontFork;
    @JsonProperty(value = "Washer_nut_plug_installation")
    private boolean WasherNutPlugInstallation;
    @JsonProperty(value = "Plug|_mounting_nut")
    private boolean PlugMountingNut;
    @JsonProperty(value = "plug_washer")
    private boolean plugWasher;
    @JsonProperty(value = "Forked rail bullet")
    private boolean ForkedRailBullet;
    @JsonProperty(value = "basket_screw")
    private boolean basketScrew;
    @JsonProperty(value = "Basket_flat_washer")
    private boolean BasketFlatWasher;
    @JsonProperty(value = " Basket_spring_washer")
    private boolean BasketSpringwasher;

    @JsonProperty(value = "create_at")
    private LocalDateTime create;

    @JsonProperty(value = "update_at")
    private LocalDateTime update;

    @JsonProperty(value = "users")
    private Set<NumBy> users = new HashSet<>();

}
