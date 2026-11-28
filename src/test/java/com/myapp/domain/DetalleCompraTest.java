package com.myapp.domain;

import static com.myapp.domain.CompraTestSamples.*;
import static com.myapp.domain.DetalleCompraTestSamples.*;
import static com.myapp.domain.ProductoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DetalleCompraTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetalleCompra.class);
        DetalleCompra detalleCompra1 = getDetalleCompraSample1();
        DetalleCompra detalleCompra2 = new DetalleCompra();
        assertThat(detalleCompra1).isNotEqualTo(detalleCompra2);

        detalleCompra2.setId(detalleCompra1.getId());
        assertThat(detalleCompra1).isEqualTo(detalleCompra2);

        detalleCompra2 = getDetalleCompraSample2();
        assertThat(detalleCompra1).isNotEqualTo(detalleCompra2);
    }

    @Test
    void compraTest() {
        DetalleCompra detalleCompra = getDetalleCompraRandomSampleGenerator();
        Compra compraBack = getCompraRandomSampleGenerator();

        detalleCompra.setCompra(compraBack);
        assertThat(detalleCompra.getCompra()).isEqualTo(compraBack);

        detalleCompra.compra(null);
        assertThat(detalleCompra.getCompra()).isNull();
    }

    @Test
    void productoTest() {
        DetalleCompra detalleCompra = getDetalleCompraRandomSampleGenerator();
        Producto productoBack = getProductoRandomSampleGenerator();

        detalleCompra.setProducto(productoBack);
        assertThat(detalleCompra.getProducto()).isEqualTo(productoBack);

        detalleCompra.producto(null);
        assertThat(detalleCompra.getProducto()).isNull();
    }
}
