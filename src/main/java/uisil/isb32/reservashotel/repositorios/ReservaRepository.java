package uisil.isb32.reservashotel.repositorios;


import uisil.isb32.reservashotel.estructuras.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
    List<Reserva> findByClienteIdCliente(Integer idCliente);
}