package cl.hospital.pacientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import cl.hospital.pacientes.model.Paciente;


public interface PacienteRepository extends JpaRepository<Paciente, Long> {

}