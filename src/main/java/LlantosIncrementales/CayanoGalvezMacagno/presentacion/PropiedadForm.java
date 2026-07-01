package LlantosIncrementales.CayanoGalvezMacagno.presentacion;

import LlantosIncrementales.CayanoGalvezMacagno.entidades.Persona;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.Propiedad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.EstadoDisponibilidad;
import LlantosIncrementales.CayanoGalvezMacagno.entidades.enums.TipoPropiedad;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PropiedadForm {

    private Long id;

    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;

    @NotBlank(message = "La ciudad es obligatoria")
    private String ciudad;

    @NotNull(message = "El tipo de propiedad es obligatorio")
    private TipoPropiedad tipo;

    @NotNull(message = "La cantidad de ambientes es obligatoria")
    @Positive(message = "La cantidad de ambientes debe ser un número positivo")
    private Integer cantidadAmbientes;

    @NotNull(message = "Los metros cuadrados son obligatorios")
    @Positive(message = "Los metros cuadrados deben ser un número positivo")
    private Double metrosCuadrados;

    private String descripcion;

    private String comodidades;

    private String fotosUrls;

    @NotNull(message = "El estado de disponibilidad es obligatorio")
    private EstadoDisponibilidad estadoDisponibilidad;

    private Long idPropietario;

    public PropiedadForm() {}

    public PropiedadForm(Propiedad p) {
        this.id = p.getId();
        this.direccion = p.getDireccion();
        this.ciudad = p.getCiudad();
        this.tipo = p.getTipo();
        this.cantidadAmbientes = p.getCantidadAmbientes();
        this.metrosCuadrados = p.getMetrosCuadrados();
        this.descripcion = p.getDescripcion();
        this.comodidades = p.getComodidades();
        this.fotosUrls = p.getFotosUrls();
        this.estadoDisponibilidad = p.getEstadoDisponibilidad();
        this.idPropietario = p.getPropietario() != null ? p.getPropietario().getId() : null;
    }

    public Propiedad toPojo(Persona propietario) {
        Propiedad p = new Propiedad();
        p.setId(this.id);
        p.setDireccion(this.direccion);
        p.setCiudad(this.ciudad);
        p.setTipo(this.tipo);
        p.setCantidadAmbientes(this.cantidadAmbientes);
        p.setMetrosCuadrados(this.metrosCuadrados);
        p.setDescripcion(this.descripcion);
        p.setComodidades(this.comodidades);
        p.setFotosUrls(this.fotosUrls);
        p.setEstadoDisponibilidad(this.estadoDisponibilidad);
        p.setPropietario(propietario);
        return p;
    }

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
    public Long getIdPropietario() { return idPropietario; }
    public void setIdPropietario(Long idPropietario) { this.idPropietario = idPropietario; }
}
