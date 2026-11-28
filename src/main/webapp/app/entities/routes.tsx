import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';
import PageNotFound from 'app/shared/error/page-not-found';

import Cliente from './cliente';
import Compra from './compra';
import DetalleCompra from './detalle-compra';
import DetalleVenta from './detalle-venta';
import Producto from './producto';
import Proveedor from './proveedor';
import Venta from './venta';
/* jhipster-needle-add-route-import - JHipster will add routes here */

export default () => {
  return (
    <div>
      <ErrorBoundaryRoutes>
        {/* prettier-ignore */}
        <Route path="/cliente/*" element={<Cliente />} />
        <Route path="/proveedor/*" element={<Proveedor />} />
        <Route path="/producto/*" element={<Producto />} />
        <Route path="/venta/*" element={<Venta />} />
        <Route path="/detalle-venta/*" element={<DetalleVenta />} />
        <Route path="/compra/*" element={<Compra />} />
        <Route path="/detalle-compra/*" element={<DetalleCompra />} />
        {/* jhipster-needle-add-route-path - JHipster will add routes here */}
        <Route path="*" element={<PageNotFound />} />
      </ErrorBoundaryRoutes>
    </div>
  );
};
