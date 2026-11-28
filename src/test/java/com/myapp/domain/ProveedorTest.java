package com.myapp.domain;

import static com.myapp.domain.CompraTestSamples.*;
import static com.myapp.domain.ProductoTestSamples.*;
import static com.myapp.domain.ProveedorTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ProveedorTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Proveedor.class);
        Proveedor proveedor1 = getProveedorSample1();
        Proveedor proveedor2 = new Proveedor();
        assertThat(proveedor1).isNotEqualTo(proveedor2);

        proveedor2.setId(proveedor1.getId());
        assertThat(proveedor1).isEqualTo(proveedor2);

        proveedor2 = getProveedorSample2();
        assertThat(proveedor1).isNotEqualTo(proveedor2);
    }

    @Test
    void productosTest() {
        Proveedor proveedor = getProveedorRandomSampleGenerator();
        Producto productoBack = getProductoRandomSampleGenerator();

        proveedor.addProductos(productoBack);
        assertThat(proveedor.getProductoses()).containsOnly(productoBack);
        assertThat(productoBack.getProveedor()).isEqualTo(proveedor);

        proveedor.removeProductos(productoBack);
        assertThat(proveedor.getProductoses()).doesNotContain(productoBack);
        assertThat(productoBack.getProveedor()).isNull();

        proveedor.productoses(new HashSet<>(Set.of(productoBack)));
        assertThat(proveedor.getProductoses()).containsOnly(productoBack);
        assertThat(productoBack.getProveedor()).isEqualTo(proveedor);

        proveedor.setProductoses(new HashSet<>());
        assertThat(proveedor.getProductoses()).doesNotContain(productoBack);
        assertThat(productoBack.getProveedor()).isNull();
    }

    @Test
    void comprasTest() {
        Proveedor proveedor = getProveedorRandomSampleGenerator();
        Compra compraBack = getCompraRandomSampleGenerator();

        proveedor.addCompras(compraBack);
        assertThat(proveedor.getComprases()).containsOnly(compraBack);
        assertThat(compraBack.getProveedor()).isEqualTo(proveedor);

        proveedor.removeCompras(compraBack);
        assertThat(proveedor.getComprases()).doesNotContain(compraBack);
        assertThat(compraBack.getProveedor()).isNull();

        proveedor.comprases(new HashSet<>(Set.of(compraBack)));
        assertThat(proveedor.getComprases()).containsOnly(compraBack);
        assertThat(compraBack.getProveedor()).isEqualTo(proveedor);

        proveedor.setComprases(new HashSet<>());
        assertThat(proveedor.getComprases()).doesNotContain(compraBack);
        assertThat(compraBack.getProveedor()).isNull();
    }
}
