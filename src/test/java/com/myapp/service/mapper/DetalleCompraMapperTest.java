package com.myapp.service.mapper;

import static com.myapp.domain.DetalleCompraAsserts.*;
import static com.myapp.domain.DetalleCompraTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DetalleCompraMapperTest {

    private DetalleCompraMapper detalleCompraMapper;

    @BeforeEach
    void setUp() {
        detalleCompraMapper = new DetalleCompraMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDetalleCompraSample1();
        var actual = detalleCompraMapper.toEntity(detalleCompraMapper.toDto(expected));
        assertDetalleCompraAllPropertiesEquals(expected, actual);
    }
}
