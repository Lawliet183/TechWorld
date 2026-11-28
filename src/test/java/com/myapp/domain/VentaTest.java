package com.myapp.domain;

import static com.myapp.domain.ClienteTestSamples.*;
import static com.myapp.domain.DetalleVentaTestSamples.*;
import static com.myapp.domain.VentaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class VentaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Venta.class);
        Venta venta1 = getVentaSample1();
        Venta venta2 = new Venta();
        assertThat(venta1).isNotEqualTo(venta2);

        venta2.setId(venta1.getId());
        assertThat(venta1).isEqualTo(venta2);

        venta2 = getVentaSample2();
        assertThat(venta1).isNotEqualTo(venta2);
    }

    @Test
    void detallesTest() {
        Venta venta = getVentaRandomSampleGenerator();
        DetalleVenta detalleVentaBack = getDetalleVentaRandomSampleGenerator();

        venta.addDetalles(detalleVentaBack);
        assertThat(venta.getDetalleses()).containsOnly(detalleVentaBack);
        assertThat(detalleVentaBack.getVenta()).isEqualTo(venta);

        venta.removeDetalles(detalleVentaBack);
        assertThat(venta.getDetalleses()).doesNotContain(detalleVentaBack);
        assertThat(detalleVentaBack.getVenta()).isNull();

        venta.detalleses(new HashSet<>(Set.of(detalleVentaBack)));
        assertThat(venta.getDetalleses()).containsOnly(detalleVentaBack);
        assertThat(detalleVentaBack.getVenta()).isEqualTo(venta);

        venta.setDetalleses(new HashSet<>());
        assertThat(venta.getDetalleses()).doesNotContain(detalleVentaBack);
        assertThat(detalleVentaBack.getVenta()).isNull();
    }

    @Test
    void clienteTest() {
        Venta venta = getVentaRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        venta.setCliente(clienteBack);
        assertThat(venta.getCliente()).isEqualTo(clienteBack);

        venta.cliente(null);
        assertThat(venta.getCliente()).isNull();
    }
}
