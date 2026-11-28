package com.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DetalleCompraDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetalleCompraDTO.class);
        DetalleCompraDTO detalleCompraDTO1 = new DetalleCompraDTO();
        detalleCompraDTO1.setId(1L);
        DetalleCompraDTO detalleCompraDTO2 = new DetalleCompraDTO();
        assertThat(detalleCompraDTO1).isNotEqualTo(detalleCompraDTO2);
        detalleCompraDTO2.setId(detalleCompraDTO1.getId());
        assertThat(detalleCompraDTO1).isEqualTo(detalleCompraDTO2);
        detalleCompraDTO2.setId(2L);
        assertThat(detalleCompraDTO1).isNotEqualTo(detalleCompraDTO2);
        detalleCompraDTO1.setId(null);
        assertThat(detalleCompraDTO1).isNotEqualTo(detalleCompraDTO2);
    }
}
