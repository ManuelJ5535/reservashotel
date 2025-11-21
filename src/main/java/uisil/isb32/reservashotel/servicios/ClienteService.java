package uisil.isb32.reservashotel.servicios;

import uisil.isb32.reservashotel.estructuras.Cliente;
import uisil.isb32.reservashotel.repositorios.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    private final ClienteRepository repo;
    public ClienteService(ClienteRepository repo) { this.repo = repo; }

    public List<Cliente> findAll() { return repo.findAll(); }
    public Optional<Cliente> findById(Integer id) { return repo.findById(id); }
    @Transactional
    public Cliente save(Cliente c) { return repo.save(c); }
}