package uisil.isb32.reservashotel.repositorios;

import uisil.isb32.reservashotel.estructuras.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface HabitacionRepository extends JpaRepository<Habitacion, Integer> {
    List<Habitacion> findByOcupadoFalse();
    Optional<Habitacion> findByNumero(Integer numero);
}