package com.myapp.service.mapper;

import com.myapp.domain.Compra;
import com.myapp.domain.DetalleCompra;
import com.myapp.domain.Producto;
import com.myapp.service.dto.CompraDTO;
import com.myapp.service.dto.DetalleCompraDTO;
import com.myapp.service.dto.ProductoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DetalleCompra} and its DTO {@link DetalleCompraDTO}.
 */
@Mapper(componentModel = "spring")
public interface DetalleCompraMapper extends EntityMapper<DetalleCompraDTO, DetalleCompra> {
    @Mapping(target = "compra", source = "compra", qualifiedByName = "compraId")
    @Mapping(target = "producto", source = "producto", qualifiedByName = "productoNombre")
    DetalleCompraDTO toDto(DetalleCompra s);

    @Named("compraId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CompraDTO toDtoCompraId(Compra compra);

    @Named("productoNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    ProductoDTO toDtoProductoNombre(Producto producto);
}
