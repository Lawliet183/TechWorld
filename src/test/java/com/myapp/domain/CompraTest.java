package com.myapp.domain;

import static com.myapp.domain.CompraTestSamples.*;
import static com.myapp.domain.DetalleCompraTestSamples.*;
import static com.myapp.domain.ProveedorTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CompraTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Compra.class);
        Compra compra1 = getCompraSample1();
        Compra compra2 = new Compra();
        assertThat(compra1).isNotEqualTo(compra2);

        compra2.setId(compra1.getId());
        assertThat(compra1).isEqualTo(compra2);

        compra2 = getCompraSample2();
        assertThat(compra1).isNotEqualTo(compra2);
    }

    @Test
    void detallesTest() {
        Compra compra = getCompraRandomSampleGenerator();
        DetalleCompra detalleCompraBack = getDetalleCompraRandomSampleGenerator();

        compra.addDetalles(detalleCompraBack);
        assertThat(compra.getDetalleses()).containsOnly(detalleCompraBack);
        assertThat(detalleCompraBack.getCompra()).isEqualTo(compra);

        compra.removeDetalles(detalleCompraBack);
        assertThat(compra.getDetalleses()).doesNotContain(detalleCompraBack);
        assertThat(detalleCompraBack.getCompra()).isNull();

        compra.detalleses(new HashSet<>(Set.of(detalleCompraBack)));
        assertThat(compra.getDetalleses()).containsOnly(detalleCompraBack);
        assertThat(detalleCompraBack.getCompra()).isEqualTo(compra);

        compra.setDetalleses(new HashSet<>());
        assertThat(compra.getDetalleses()).doesNotContain(detalleCompraBack);
        assertThat(detalleCompraBack.getCompra()).isNull();
    }

    @Test
    void proveedorTest() {
        Compra compra = getCompraRandomSampleGenerator();
        Proveedor proveedorBack = getProveedorRandomSampleGenerator();

        compra.setProveedor(proveedorBack);
        assertThat(compra.getProveedor()).isEqualTo(proveedorBack);

        compra.proveedor(null);
        assertThat(compra.getProveedor()).isNull();
    }
}
