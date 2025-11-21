package uisil.isb32.reservashotel.estructuras;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "Habitacion")
public class Habitacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idHabitacion;

    @Column(nullable = false, unique = true)
    private Integer numero;

    @Column(length = 50, nullable = false)
    private String tipo;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private Boolean ocupado;

    // Getters y setters (o usa Lombok)
    public Integer getIdHabitacion() { return idHabitacion; }
    public void setIdHabitacion(Integer id) { this.idHabitacion = id; }
    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public Boolean getOcupado() { return ocupado; }
    public void setOcupado(Boolean ocupado) { this.ocupado = ocupado; }
}