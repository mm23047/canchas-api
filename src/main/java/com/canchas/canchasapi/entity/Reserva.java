package com.canchas.canchasapi.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 12)
    private String codigo;

    // Solo el número; así no dependemos de la entidad Cancha de Kevin
    @Column(name = "cancha_id", nullable = false)
    private Long canchaId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoReserva tipo = TipoReserva.CLIENTE;

    private String nombre;
    private String telefono;
    private String correo;
    private String motivo;

    @Column(nullable = false)
    private Instant inicio;

    @Column(nullable = false)
    private Instant fin;

    @Column(nullable = false)
    private BigDecimal total = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoReserva estado = EstadoReserva.PENDIENTE;

    @Column(name = "expira_en")
    private Instant expiraEn;

    // null = reserva en línea; con valor = id del personal de ventanilla
    @Column(name = "creada_por")
    private Long creadaPor;

    // La llena la base con now(); la entidad nunca la escribe
    @Column(name = "creada_en", insertable = false, updatable = false)
    private Instant creadaEn;

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public Long getCanchaId() { return canchaId; }
    public void setCanchaId(Long canchaId) { this.canchaId = canchaId; }
    public TipoReserva getTipo() { return tipo; }
    public void setTipo(TipoReserva tipo) { this.tipo = tipo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public Instant getInicio() { return inicio; }
    public void setInicio(Instant inicio) { this.inicio = inicio; }
    public Instant getFin() { return fin; }
    public void setFin(Instant fin) { this.fin = fin; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public EstadoReserva getEstado() { return estado; }
    public void setEstado(EstadoReserva estado) { this.estado = estado; }
    public Instant getExpiraEn() { return expiraEn; }
    public void setExpiraEn(Instant expiraEn) { this.expiraEn = expiraEn; }
    public Long getCreadaPor() { return creadaPor; }
    public void setCreadaPor(Long creadaPor) { this.creadaPor = creadaPor; }
    public Instant getCreadaEn() { return creadaEn; }
}
