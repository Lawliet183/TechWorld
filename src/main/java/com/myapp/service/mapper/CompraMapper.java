package com.myapp.service.mapper;

import com.myapp.domain.Compra;
import com.myapp.domain.Proveedor;
import com.myapp.domain.User;
import com.myapp.service.dto.CompraDTO;
import com.myapp.service.dto.ProveedorDTO;
import com.myapp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Compra} and its DTO {@link CompraDTO}.
 */
@Mapper(componentModel = "spring")
public interface CompraMapper extends EntityMapper<CompraDTO, Compra> {
    @Mapping(target = "usuario", source = "usuario", qualifiedByName = "userLogin")
    @Mapping(target = "proveedor", source = "proveedor", qualifiedByName = "proveedorNombre")
    CompraDTO toDto(Compra s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);

    @Named("proveedorNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    ProveedorDTO toDtoProveedorNombre(Proveedor proveedor);
}
