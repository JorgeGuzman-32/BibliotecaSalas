package biblioteca.salas.duoc.biblioteca.salas.duoc.repository;

import biblioteca.salas.duoc.biblioteca.salas.duoc.model.Reserva;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {

    List<Reserva> findBySalaCodigo(Integer codigoSala);

    List<Reserva> findByEstudiante(Integer idEstudiante);

    List<Reserva> findByFechaSolicitadReservas(Date fecha);

    List<Reserva> findByEstado(Integer estado);

    List<Reserva> findByFechaSolicitadaBetween(Date start, Date end);

    long countByEstudianteId(Integer idEstudiante);
}