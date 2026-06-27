package cl.duoc.app.ms_reservas_db.repository;

import cl.duoc.app.ms_reservas_db.model.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}
