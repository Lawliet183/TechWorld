import cliente from 'app/entities/cliente/cliente.reducer';
import compra from 'app/entities/compra/compra.reducer';
import detalleCompra from 'app/entities/detalle-compra/detalle-compra.reducer';
import detalleVenta from 'app/entities/detalle-venta/detalle-venta.reducer';
import producto from 'app/entities/producto/producto.reducer';
import proveedor from 'app/entities/proveedor/proveedor.reducer';
import venta from 'app/entities/venta/venta.reducer';
/* jhipster-needle-add-reducer-import - JHipster will add reducer here */

const entitiesReducers = {
  cliente,
  proveedor,
  producto,
  venta,
  detalleVenta,
  compra,
  detalleCompra,
  // jhipster-needle-add-reducer-combine - JHipster will add reducer here
};

export default entitiesReducers;
