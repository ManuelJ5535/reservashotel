package uisil.isb32.reservashotel.repositorios;

import uisil.isb32.reservashotel.estructuras.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> { }