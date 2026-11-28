package com.myapp.service.mapper;

import com.myapp.domain.DetalleVenta;
import com.myapp.domain.Producto;
import com.myapp.domain.Venta;
import com.myapp.service.dto.DetalleVentaDTO;
import com.myapp.service.dto.ProductoDTO;
import com.myapp.service.dto.VentaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DetalleVenta} and its DTO {@link DetalleVentaDTO}.
 */
@Mapper(componentModel = "spring")
public interface DetalleVentaMapper extends EntityMapper<DetalleVentaDTO, DetalleVenta> {
    @Mapping(target = "producto", source = "producto", qualifiedByName = "productoNombre")
    @Mapping(target = "venta", source = "venta", qualifiedByName = "ventaId")
    DetalleVentaDTO toDto(DetalleVenta s);

    @Named("productoNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    ProductoDTO toDtoProductoNombre(Producto producto);

    @Named("ventaId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    VentaDTO toDtoVentaId(Venta venta);
}
