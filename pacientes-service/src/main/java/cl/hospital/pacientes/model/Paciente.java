package cl.hospital.pacientes.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "pacientes")
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "Debe tener entre 2 a 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El documento es obligatorio")
    @Column(unique = true, nullable = false, length = 20)
    private String documento;

    @Past(message = "La fecha de nacimiento debe ser una fecha en el pasada")
    @Column(name = "Fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;
}
