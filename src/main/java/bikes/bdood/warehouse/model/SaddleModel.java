package bikes.bdood.warehouse.model;

import bikes.bdood.warehouse.entity.NumBy;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.validation.annotation.ValidationAnnotationUtils;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SaddleModel implements Serializable {

    @JsonProperty(value = "id")
    private Long id;

    @JsonProperty(value = "Saddle_grip_holder")
    private boolean SaddleGripHolder;
    @JsonProperty(value = "saddle_chassis")
    private boolean saddleChassis;
    @JsonProperty(value = "saddle_nut")
    private boolean saddlenut;
    @JsonProperty(value = "saddle_bolt")
    private boolean saddleBolt;
    @JsonProperty(value = "Internal_saddle_clamp_holder")
    private boolean InternalSaddleClampHolder;
    @JsonProperty(value = "External_saddle_clamp_holder")
    private boolean ExternalSaddleClampHolder;
    @JsonProperty(value = "Saddle_bar_holder")
    private boolean SaddleBarHolder;
    @JsonProperty(value = "Saddle_bar_slider")
    private boolean SaddleBarSlider;
    @JsonProperty(value = "Saddle_lock_body")
    private boolean SaddleLockBody;
    @JsonProperty(value = "Saddle_lock_handle")
    private boolean SaddleLockHandle;
    @JsonProperty(value = "Saddle_lock_body_bolt")
    private boolean SaddleLockBodyBolt;
    @JsonProperty(value = "Saddle_lock_body_nut")
    private boolean SaddleLockBodyNut;
    @JsonProperty(value = "Saddle_lock_knob_spacer")
    private boolean SaddleLockknobspacer;
    @JsonProperty(value = "Allen_screw")
    private boolean AllenScrew;
    @JsonProperty(value = "Saddle_lock_handle_pin")
    private boolean SaddleLockHandlePin;
    @JsonProperty(value = "Saddle_stiffener")
    private boolean SaddleStiffener;

    @JsonProperty(value = "create_at")
    private LocalDateTime create;

    @JsonProperty(value = "update_at")
    private LocalDateTime update;


    @JsonProperty(value = "users")
    private Set<NumBy> users = new HashSet<>();
}

