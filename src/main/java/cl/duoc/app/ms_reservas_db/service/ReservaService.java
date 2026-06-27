package cl.duoc.app.ms_reservas_db.service;

import cl.duoc.app.ms_reservas_db.model.dto.ReservaDTO;
import cl.duoc.app.ms_reservas_db.model.entity.Reserva;
import cl.duoc.app.ms_reservas_db.repository.ReservaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Slf4j
public class ReservaService {
    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public List<ReservaDTO> listar() {
        log.info("DB - listando reservas");
        return repository.findAll().stream()
                .map(this::convertirADTO)
                .toList();
    }

    public ReservaDTO crear(ReservaDTO dto) {
        log.info("DB - creando reserva para cliente {} y habitación {}", dto.getClienteId(), dto.getHabitacionId());
        Reserva entidad = convertirAEntidad(dto);
        Reserva guardada = repository.save(entidad);
        log.info("DB - reserva creada con ID: {}", guardada.getId());
        return convertirADTO(guardada);
    }

    public ReservaDTO obtenerPorId(Long id) {
        Reserva entidad = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada con id: " + id));
        return convertirADTO(entidad);
    }

    public ReservaDTO actualizar(Long id, ReservaDTO dto) {
        Reserva entidad = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada con id: " + id));
        entidad.setClienteId(dto.getClienteId());
        entidad.setHabitacionId(dto.getHabitacionId());
        entidad.setFechaInicio(dto.getFechaInicio());
        entidad.setFechaFin(dto.getFechaFin());
        entidad.setEstado(dto.getEstado() != null ? dto.getEstado() : "ACTIVA");
        Reserva actualizada = repository.save(entidad);
        return convertirADTO(actualizada);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Reserva no encontrada con id: " + id);
        }
        repository.deleteById(id);
        log.info("DB - eliminada reserva con id: {}", id);
    }

    private ReservaDTO convertirADTO(Reserva entidad) {
        return new ReservaDTO(
                entidad.getId(),
                entidad.getClienteId(),
                entidad.getHabitacionId(),
                entidad.getFechaInicio(),
                entidad.getFechaFin(),
                entidad.getEstado()
        );
    }

    private Reserva convertirAEntidad(ReservaDTO dto) {
        Reserva entidad = new Reserva();
        entidad.setId(dto.getId());
        entidad.setClienteId(dto.getClienteId());
        entidad.setHabitacionId(dto.getHabitacionId());
        entidad.setFechaInicio(dto.getFechaInicio());
        entidad.setFechaFin(dto.getFechaFin());
        entidad.setEstado(dto.getEstado() != null ? dto.getEstado() : "ACTIVA");
        return entidad;
    }
}