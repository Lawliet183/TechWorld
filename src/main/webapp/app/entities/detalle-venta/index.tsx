import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import DetalleVenta from './detalle-venta';
import DetalleVentaDeleteDialog from './detalle-venta-delete-dialog';
import DetalleVentaDetail from './detalle-venta-detail';
import DetalleVentaUpdate from './detalle-venta-update';

const DetalleVentaRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<DetalleVenta />} />
    <Route path="new" element={<DetalleVentaUpdate />} />
    <Route path=":id">
      <Route index element={<DetalleVentaDetail />} />
      <Route path="edit" element={<DetalleVentaUpdate />} />
      <Route path="delete" element={<DetalleVentaDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default DetalleVentaRoutes;
