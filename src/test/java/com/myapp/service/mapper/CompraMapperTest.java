package com.myapp.service.mapper;

import static com.myapp.domain.CompraAsserts.*;
import static com.myapp.domain.CompraTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CompraMapperTest {

    private CompraMapper compraMapper;

    @BeforeEach
    void setUp() {
        compraMapper = new CompraMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCompraSample1();
        var actual = compraMapper.toEntity(compraMapper.toDto(expected));
        assertCompraAllPropertiesEquals(expected, actual);
    }
}
