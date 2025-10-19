package jpa;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "medicamentos")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Medicamento extends Base {

    private String nombre;
    private String droga;
    private int pesoEnGramos;

}
