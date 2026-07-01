package LlantosIncrementales.CayanoGalvezMacagno.entidades;

import java.util.ArrayList;
import java.util.List;

import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.EstadoDisponibilidad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.TipoPropiedad;
import jakarta.persistence.*;

@Entity
public class Propiedad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String direccion;

    @Column(nullable = false)
    private String ciudad;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoPropiedad tipo;

    @Column(nullable = false)
    private Integer cantidadAmbientes;

    @Column(nullable = false)
    private Double metrosCuadrados;

    @Column(length = 2000)
    private String descripcion;

    private String comodidades;

    @Column(length = 2000)
    private String fotosUrls;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoDisponibilidad estadoDisponibilidad;

    @Column(nullable = false)
    private boolean eliminada;

    @ManyToOne
    @JoinColumn(name = "id_propietario")
    private Persona propietario;

    @OneToMany(mappedBy = "propiedad", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HistorialEstadoPropiedad> historialEstados = new ArrayList<>();

    public Propiedad() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public TipoPropiedad getTipo() { return tipo; }
    public void setTipo(TipoPropiedad tipo) { this.tipo = tipo; }
    public Integer getCantidadAmbientes() { return cantidadAmbientes; }
    public void setCantidadAmbientes(Integer cantidadAmbientes) { this.cantidadAmbientes = cantidadAmbientes; }
    public Double getMetrosCuadrados() { return metrosCuadrados; }
    public void setMetrosCuadrados(Double metrosCuadrados) { this.metrosCuadrados = metrosCuadrados; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getComodidades() { return comodidades; }
    public void setComodidades(String comodidades) { this.comodidades = comodidades; }
    public String getFotosUrls() { return fotosUrls; }
    public void setFotosUrls(String fotosUrls) { this.fotosUrls = fotosUrls; }
    public EstadoDisponibilidad getEstadoDisponibilidad() { return estadoDisponibilidad; }
    public void setEstadoDisponibilidad(EstadoDisponibilidad estadoDisponibilidad) { this.estadoDisponibilidad = estadoDisponibilidad; }
    public boolean isEliminada() { return eliminada; }
    public void setEliminada(boolean eliminada) { this.eliminada = eliminada; }
    public Persona getPropietario() { return propietario; }
    public void setPropietario(Persona propietario) { this.propietario = propietario; }
    public List<HistorialEstadoPropiedad> getHistorialEstados() { return historialEstados; }
    public void setHistorialEstados(List<HistorialEstadoPropiedad> historialEstados) { this.historialEstados = historialEstados; }
}
