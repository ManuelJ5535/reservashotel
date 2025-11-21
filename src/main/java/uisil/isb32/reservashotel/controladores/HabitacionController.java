package uisil.isb32.reservashotel.controladores;

import uisil.isb32.reservashotel.estructuras.Habitacion;
import uisil.isb32.reservashotel.servicios.HabitacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habitaciones")
public class HabitacionController {
    private final HabitacionService service;
    public HabitacionController(HabitacionService service) { this.service = service; }

    @GetMapping
    public List<Habitacion> getAll() { return service.findAll(); }

    @GetMapping("/disponibles")
    public List<Habitacion> getDisponibles() { return service.findDisponibles(); }

    @GetMapping("/{id}")
    public ResponseEntity<Habitacion> getById(@PathVariable Integer id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Habitacion> crear(@RequestBody Habitacion h) {
        Habitacion saved = service.save(h);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}/ocupada")
    public ResponseEntity<Habitacion> marcarOcupada(@PathVariable Integer id, @RequestParam boolean ocupado) {
        try {
            Habitacion h = service.marcarOcupada(id, ocupado);
            return ResponseEntity.ok(h);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}