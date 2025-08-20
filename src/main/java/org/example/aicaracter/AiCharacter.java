package org.example.aicaracter;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AiCharacter {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{character.name.notblank}")
    @Size(min = 3, max = 40, message = "{validation.name.size}")
    private String name;

    @NotBlank(message = "{validation.species.notblank}")
    @Pattern(regexp = "HUMAN|CYBORG|ALIEN|ANDROID", message = "{validation.species.pattern}")
    private String species;

    @NotNull(message = "{validation.level.notnull}")
    @Min(value = 1, message = "{validation.level.min}")
    @Max(value = 100, message = "{validation.level.max}")
    private Integer startingLevel;

    @NotBlank(message = "{validation.ability.notblank}")
    @Size(max = 60, message = "{validation.ability.size}")
    private String specialAbility;

    @Size(max = 280, message = "{character.bio.size}")
    private String bio;

    @NotNull(message = "{validation.creationDate.notnull}")
    @PastOrPresent(message = "{validation.creationDate.pastOrPresent}")
    private LocalDate creationDate;
}
