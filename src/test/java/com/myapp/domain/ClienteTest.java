package com.myapp.domain;

import static com.myapp.domain.ClienteTestSamples.*;
import static com.myapp.domain.VentaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ClienteTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Cliente.class);
        Cliente cliente1 = getClienteSample1();
        Cliente cliente2 = new Cliente();
        assertThat(cliente1).isNotEqualTo(cliente2);

        cliente2.setId(cliente1.getId());
        assertThat(cliente1).isEqualTo(cliente2);

        cliente2 = getClienteSample2();
        assertThat(cliente1).isNotEqualTo(cliente2);
    }

    @Test
    void ventasTest() {
        Cliente cliente = getClienteRandomSampleGenerator();
        Venta ventaBack = getVentaRandomSampleGenerator();

        cliente.addVentas(ventaBack);
        assertThat(cliente.getVentases()).containsOnly(ventaBack);
        assertThat(ventaBack.getCliente()).isEqualTo(cliente);

        cliente.removeVentas(ventaBack);
        assertThat(cliente.getVentases()).doesNotContain(ventaBack);
        assertThat(ventaBack.getCliente()).isNull();

        cliente.ventases(new HashSet<>(Set.of(ventaBack)));
        assertThat(cliente.getVentases()).containsOnly(ventaBack);
        assertThat(ventaBack.getCliente()).isEqualTo(cliente);

        cliente.setVentases(new HashSet<>());
        assertThat(cliente.getVentases()).doesNotContain(ventaBack);
        assertThat(ventaBack.getCliente()).isNull();
    }
}
