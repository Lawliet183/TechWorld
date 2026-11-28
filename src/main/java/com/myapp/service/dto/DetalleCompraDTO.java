package com.myapp.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.myapp.domain.DetalleCompra} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DetalleCompraDTO implements Serializable {

    private Long id;

    @NotNull
    @Min(value = 1)
    private Integer cantidad;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal precioCompra;

    @NotNull
    private CompraDTO compra;

    @NotNull
    private ProductoDTO producto;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(BigDecimal precioCompra) {
        this.precioCompra = precioCompra;
    }

    public CompraDTO getCompra() {
        return compra;
    }

    public void setCompra(CompraDTO compra) {
        this.compra = compra;
    }

    public ProductoDTO getProducto() {
        return producto;
    }

    public void setProducto(ProductoDTO producto) {
        this.producto = producto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DetalleCompraDTO)) {
            return false;
        }

        DetalleCompraDTO detalleCompraDTO = (DetalleCompraDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, detalleCompraDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DetalleCompraDTO{" +
            "id=" + getId() +
            ", cantidad=" + getCantidad() +
            ", precioCompra=" + getPrecioCompra() +
            ", compra=" + getCompra() +
            ", producto=" + getProducto() +
            "}";
    }
}
