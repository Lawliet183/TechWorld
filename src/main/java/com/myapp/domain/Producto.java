package com.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Producto.
 */
@Entity
@Table(name = "producto")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Producto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "precio_compra", precision = 21, scale = 2, nullable = false)
    private BigDecimal precioCompra;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "porcentaje_ganancia", precision = 21, scale = 2, nullable = false)
    private BigDecimal porcentajeGanancia;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "precio_venta", precision = 21, scale = 2, nullable = false)
    private BigDecimal precioVenta;

    @NotNull
    @Min(value = 0)
    @Column(name = "stock", nullable = false)
    private Integer stock;

    @NotNull
    @Min(value = 0)
    @Column(name = "stock_minimo", nullable = false)
    private Integer stockMinimo;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "producto")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "compra", "producto" }, allowSetters = true)
    private Set<DetalleCompra> detalleComprases = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "producto")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "producto", "venta" }, allowSetters = true)
    private Set<DetalleVenta> detalleVentases = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "productoses", "comprases" }, allowSetters = true)
    private Proveedor proveedor;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Producto id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public Producto nombre(String nombre) {
        this.setNombre(nombre);
        return this;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public Producto descripcion(String descripcion) {
        this.setDescripcion(descripcion);
        return this;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecioCompra() {
        return this.precioCompra;
    }

    public Producto precioCompra(BigDecimal precioCompra) {
        this.setPrecioCompra(precioCompra);
        return this;
    }

    public void setPrecioCompra(BigDecimal precioCompra) {
        this.precioCompra = precioCompra;
    }

    public BigDecimal getPorcentajeGanancia() {
        return this.porcentajeGanancia;
    }

    public Producto porcentajeGanancia(BigDecimal porcentajeGanancia) {
        this.setPorcentajeGanancia(porcentajeGanancia);
        return this;
    }

    public void setPorcentajeGanancia(BigDecimal porcentajeGanancia) {
        this.porcentajeGanancia = porcentajeGanancia;
    }

    public BigDecimal getPrecioVenta() {
        return this.precioVenta;
    }

    public Producto precioVenta(BigDecimal precioVenta) {
        this.setPrecioVenta(precioVenta);
        return this;
    }

    public void setPrecioVenta(BigDecimal precioVenta) {
        this.precioVenta = precioVenta;
    }

    public Integer getStock() {
        return this.stock;
    }

    public Producto stock(Integer stock) {
        this.setStock(stock);
        return this;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getStockMinimo() {
        return this.stockMinimo;
    }

    public Producto stockMinimo(Integer stockMinimo) {
        this.setStockMinimo(stockMinimo);
        return this;
    }

    public void setStockMinimo(Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public Set<DetalleCompra> getDetalleComprases() {
        return this.detalleComprases;
    }

    public void setDetalleComprases(Set<DetalleCompra> detalleCompras) {
        if (this.detalleComprases != null) {
            this.detalleComprases.forEach(i -> i.setProducto(null));
        }
        if (detalleCompras != null) {
            detalleCompras.forEach(i -> i.setProducto(this));
        }
        this.detalleComprases = detalleCompras;
    }

    public Producto detalleComprases(Set<DetalleCompra> detalleCompras) {
        this.setDetalleComprases(detalleCompras);
        return this;
    }

    public Producto addDetalleCompras(DetalleCompra detalleCompra) {
        this.detalleComprases.add(detalleCompra);
        detalleCompra.setProducto(this);
        return this;
    }

    public Producto removeDetalleCompras(DetalleCompra detalleCompra) {
        this.detalleComprases.remove(detalleCompra);
        detalleCompra.setProducto(null);
        return this;
    }

    public Set<DetalleVenta> getDetalleVentases() {
        return this.detalleVentases;
    }

    public void setDetalleVentases(Set<DetalleVenta> detalleVentas) {
        if (this.detalleVentases != null) {
            this.detalleVentases.forEach(i -> i.setProducto(null));
        }
        if (detalleVentas != null) {
            detalleVentas.forEach(i -> i.setProducto(this));
        }
        this.detalleVentases = detalleVentas;
    }

    public Producto detalleVentases(Set<DetalleVenta> detalleVentas) {
        this.setDetalleVentases(detalleVentas);
        return this;
    }

    public Producto addDetalleVentas(DetalleVenta detalleVenta) {
        this.detalleVentases.add(detalleVenta);
        detalleVenta.setProducto(this);
        return this;
    }

    public Producto removeDetalleVentas(DetalleVenta detalleVenta) {
        this.detalleVentases.remove(detalleVenta);
        detalleVenta.setProducto(null);
        return this;
    }

    public Proveedor getProveedor() {
        return this.proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Producto proveedor(Proveedor proveedor) {
        this.setProveedor(proveedor);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Producto)) {
            return false;
        }
        return getId() != null && getId().equals(((Producto) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Producto{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            ", descripcion='" + getDescripcion() + "'" +
            ", precioCompra=" + getPrecioCompra() +
            ", porcentajeGanancia=" + getPorcentajeGanancia() +
            ", precioVenta=" + getPrecioVenta() +
            ", stock=" + getStock() +
            ", stockMinimo=" + getStockMinimo() +
            "}";
    }
}
