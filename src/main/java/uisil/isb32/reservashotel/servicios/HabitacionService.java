package uisil.isb32.reservashotel.servicios;

import uisil.isb32.reservashotel.estructuras.Habitacion;
import uisil.isb32.reservashotel.repositorios.HabitacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class HabitacionService {
    private final HabitacionRepository repo;
    public HabitacionService(HabitacionRepository repo) { this.repo = repo; }

    public List<Habitacion> findAll() { return repo.findAll(); }
    public List<Habitacion> findDisponibles() { return repo.findByOcupadoFalse(); }
    public Optional<Habitacion> findById(Integer id) { return repo.findById(id); }
    @Transactional
    public Habitacion save(Habitacion h) { return repo.save(h); }

    @Transactional
    public Habitacion marcarOcupada(Integer id, boolean ocupado) {
        Habitacion h = repo.findById(id).orElseThrow(() -> new RuntimeException("Habitación no encontrada"));
        h.setOcupado(ocupado);
        return repo.save(h);
    }
}