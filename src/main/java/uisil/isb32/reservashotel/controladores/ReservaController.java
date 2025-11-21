package uisil.isb32.reservashotel.controladores;

import uisil.isb32.reservashotel.dto.ReservaRequest;
import uisil.isb32.reservashotel.estructuras.Reserva;
import uisil.isb32.reservashotel.servicios.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {
    private final ReservaService service;
    public ReservaController(ReservaService service) { this.service = service; }

    @GetMapping
    public List<Reserva> getAll() { return service.findAll(); }

    @PostMapping
    public ResponseEntity<Reserva> crear(@Valid @RequestBody ReservaRequest req) {
        return ResponseEntity.ok(service.crearReserva(req));
    }

    @PutMapping("/{id}/cambiar-habitacion")
    public ResponseEntity<Reserva> cambiarHabitacion(@PathVariable Integer id, @RequestParam Integer nuevaHabitacionId) {
        try {
            return ResponseEntity.ok(service.cambiarHabitacionReserva(id, nuevaHabitacionId));
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reserva> update(@PathVariable Integer id, @Valid @RequestBody ReservaRequest req) {
        try {
            return ResponseEntity.ok(service.updateReserva(id, req));
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
