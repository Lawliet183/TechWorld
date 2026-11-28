import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import DetalleCompra from './detalle-compra';
import DetalleCompraDeleteDialog from './detalle-compra-delete-dialog';
import DetalleCompraDetail from './detalle-compra-detail';
import DetalleCompraUpdate from './detalle-compra-update';

const DetalleCompraRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<DetalleCompra />} />
    <Route path="new" element={<DetalleCompraUpdate />} />
    <Route path=":id">
      <Route index element={<DetalleCompraDetail />} />
      <Route path="edit" element={<DetalleCompraUpdate />} />
      <Route path="delete" element={<DetalleCompraDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default DetalleCompraRoutes;
