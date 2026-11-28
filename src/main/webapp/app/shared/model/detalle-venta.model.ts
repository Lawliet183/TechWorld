import { IProducto } from 'app/shared/model/producto.model';
import { IVenta } from 'app/shared/model/venta.model';

export interface IDetalleVenta {
  id?: number;
  cantidad?: number;
  precioUnitario?: number;
  producto?: IProducto;
  venta?: IVenta;
}

export const defaultValue: Readonly<IDetalleVenta> = {};
