package uisil.isb32.reservashotel.repositorios;

import uisil.isb32.reservashotel.estructuras.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> { }
