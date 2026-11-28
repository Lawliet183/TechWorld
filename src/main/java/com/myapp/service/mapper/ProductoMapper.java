package com.myapp.service.mapper;

import com.myapp.domain.Producto;
import com.myapp.domain.Proveedor;
import com.myapp.service.dto.ProductoDTO;
import com.myapp.service.dto.ProveedorDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Producto} and its DTO {@link ProductoDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProductoMapper extends EntityMapper<ProductoDTO, Producto> {
    @Mapping(target = "proveedor", source = "proveedor", qualifiedByName = "proveedorNombre")
    ProductoDTO toDto(Producto s);

    @Named("proveedorNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    ProveedorDTO toDtoProveedorNombre(Proveedor proveedor);
}
