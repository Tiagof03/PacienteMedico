package jpa;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "historia_clinica")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class HistoriaClinica extends Base {

    private String descripcion;

    @OneToOne
    private Paciente paciente;
}