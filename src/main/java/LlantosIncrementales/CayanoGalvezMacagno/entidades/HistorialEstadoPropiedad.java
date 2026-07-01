package LlantosIncrementales.CayanoGalvezMacagno.entidades;

import java.time.LocalDateTime;

import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.EstadoDisponibilidad;
import jakarta.persistence.*;

@Entity
public class HistorialEstadoPropiedad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoDisponibilidad estado;

    @Column(nullable = false)
    private LocalDateTime fechaHora;

    @ManyToOne
    @JoinColumn(name = "id_propiedad", nullable = false)
    private Propiedad propiedad;

    public HistorialEstadoPropiedad() {}

    public HistorialEstadoPropiedad(EstadoDisponibilidad estado, Propiedad propiedad) {
        this.estado = estado;
        this.fechaHora = LocalDateTime.now();
        this.propiedad = propiedad;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public EstadoDisponibilidad getEstado() { return estado; }
    public void setEstado(EstadoDisponibilidad estado) { this.estado = estado; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public Propiedad getPropiedad() { return propiedad; }
    public void setPropiedad(Propiedad propiedad) { this.propiedad = propiedad; }
}
