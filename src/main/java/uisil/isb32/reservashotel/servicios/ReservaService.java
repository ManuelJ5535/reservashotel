package uisil.isb32.reservashotel.servicios;

import uisil.isb32.reservashotel.dto.ReservaRequest;
import uisil.isb32.reservashotel.estructuras.Cliente;
import uisil.isb32.reservashotel.estructuras.Habitacion;
import uisil.isb32.reservashotel.estructuras.Reserva;
import uisil.isb32.reservashotel.repositorios.ClienteRepository;
import uisil.isb32.reservashotel.repositorios.HabitacionRepository;
import uisil.isb32.reservashotel.repositorios.ReservaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservaService {
    private final ReservaRepository reservaRepo;
    private final ClienteRepository clienteRepo;
    private final HabitacionRepository habitacionRepo;

    public ReservaService(ReservaRepository reservaRepo, ClienteRepository clienteRepo, HabitacionRepository habitacionRepo) {
        this.reservaRepo = reservaRepo;
        this.clienteRepo = clienteRepo;
        this.habitacionRepo = habitacionRepo;
    }

    public List<Reserva> findAll() { return reservaRepo.findAll(); }

    @Transactional
    public Reserva crearReserva(ReservaRequest req) {
        Cliente cliente = clienteRepo.findById(req.getIdCliente()).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        Habitacion habitacion = habitacionRepo.findById(req.getIdHabitacion()).orElseThrow(() -> new RuntimeException("Habitación no encontrada"));

        Reserva r = new Reserva();
        r.setCliente(cliente);
        r.setHabitacion(habitacion);
        r.setFechaInicio(req.getFechaInicio());
        r.setFechaFin(req.getFechaFin());

        // opcional: marcar habitación ocupada automáticamente
        habitacion.setOcupado(true);
        habitacionRepo.save(habitacion);

        return reservaRepo.save(r);
    }

    @Transactional
    public Reserva cambiarHabitacionReserva(Integer idReserva, Integer nuevaHabitacionId) {
        Reserva r = reservaRepo.findById(idReserva).orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
        Habitacion antigua = r.getHabitacion();
        Habitacion nueva = habitacionRepo.findById(nuevaHabitacionId).orElseThrow(() -> new RuntimeException("Habitación nueva no encontrada"));

        // Actualizar ocupado flags (simple ejemplo)
        antigua.setOcupado(false);
        nueva.setOcupado(true);
        habitacionRepo.save(antigua);
        habitacionRepo.save(nueva);

        r.setHabitacion(nueva);
        return reservaRepo.save(r);
    }

    @Transactional
    public Reserva updateReserva(Integer idReserva, ReservaRequest req) {
        Reserva r = reservaRepo.findById(idReserva).orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
        r.setFechaInicio(req.getFechaInicio());
        r.setFechaFin(req.getFechaFin());
        // si se cambia cliente/habitación puedes manejarlo aquí
        return reservaRepo.save(r);
    }
}