package com.myapp.domain;

import static com.myapp.domain.DetalleCompraTestSamples.*;
import static com.myapp.domain.DetalleVentaTestSamples.*;
import static com.myapp.domain.ProductoTestSamples.*;
import static com.myapp.domain.ProveedorTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ProductoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Producto.class);
        Producto producto1 = getProductoSample1();
        Producto producto2 = new Producto();
        assertThat(producto1).isNotEqualTo(producto2);

        producto2.setId(producto1.getId());
        assertThat(producto1).isEqualTo(producto2);

        producto2 = getProductoSample2();
        assertThat(producto1).isNotEqualTo(producto2);
    }

    @Test
    void detalleComprasTest() {
        Producto producto = getProductoRandomSampleGenerator();
        DetalleCompra detalleCompraBack = getDetalleCompraRandomSampleGenerator();

        producto.addDetalleCompras(detalleCompraBack);
        assertThat(producto.getDetalleComprases()).containsOnly(detalleCompraBack);
        assertThat(detalleCompraBack.getProducto()).isEqualTo(producto);

        producto.removeDetalleCompras(detalleCompraBack);
        assertThat(producto.getDetalleComprases()).doesNotContain(detalleCompraBack);
        assertThat(detalleCompraBack.getProducto()).isNull();

        producto.detalleComprases(new HashSet<>(Set.of(detalleCompraBack)));
        assertThat(producto.getDetalleComprases()).containsOnly(detalleCompraBack);
        assertThat(detalleCompraBack.getProducto()).isEqualTo(producto);

        producto.setDetalleComprases(new HashSet<>());
        assertThat(producto.getDetalleComprases()).doesNotContain(detalleCompraBack);
        assertThat(detalleCompraBack.getProducto()).isNull();
    }

    @Test
    void detalleVentasTest() {
        Producto producto = getProductoRandomSampleGenerator();
        DetalleVenta detalleVentaBack = getDetalleVentaRandomSampleGenerator();

        producto.addDetalleVentas(detalleVentaBack);
        assertThat(producto.getDetalleVentases()).containsOnly(detalleVentaBack);
        assertThat(detalleVentaBack.getProducto()).isEqualTo(producto);

        producto.removeDetalleVentas(detalleVentaBack);
        assertThat(producto.getDetalleVentases()).doesNotContain(detalleVentaBack);
        assertThat(detalleVentaBack.getProducto()).isNull();

        producto.detalleVentases(new HashSet<>(Set.of(detalleVentaBack)));
        assertThat(producto.getDetalleVentases()).containsOnly(detalleVentaBack);
        assertThat(detalleVentaBack.getProducto()).isEqualTo(producto);

        producto.setDetalleVentases(new HashSet<>());
        assertThat(producto.getDetalleVentases()).doesNotContain(detalleVentaBack);
        assertThat(detalleVentaBack.getProducto()).isNull();
    }

    @Test
    void proveedorTest() {
        Producto producto = getProductoRandomSampleGenerator();
        Proveedor proveedorBack = getProveedorRandomSampleGenerator();

        producto.setProveedor(proveedorBack);
        assertThat(producto.getProveedor()).isEqualTo(proveedorBack);

        producto.proveedor(null);
        assertThat(producto.getProveedor()).isNull();
    }
}
