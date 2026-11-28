import React from 'react';
import { Translate } from 'react-jhipster';

import MenuItem from 'app/shared/layout/menus/menu-item';

const EntitiesMenu = () => {
  return (
    <>
      {/* prettier-ignore */}
      <MenuItem icon="asterisk" to="/cliente">
        <Translate contentKey="global.menu.entities.cliente" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/proveedor">
        <Translate contentKey="global.menu.entities.proveedor" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/producto">
        <Translate contentKey="global.menu.entities.producto" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/venta">
        <Translate contentKey="global.menu.entities.venta" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/detalle-venta">
        <Translate contentKey="global.menu.entities.detalleVenta" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/compra">
        <Translate contentKey="global.menu.entities.compra" />
      </MenuItem>
      <MenuItem icon="asterisk" to="/detalle-compra">
        <Translate contentKey="global.menu.entities.detalleCompra" />
      </MenuItem>
      {/* jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here */}
    </>
  );
};

export default EntitiesMenu;
