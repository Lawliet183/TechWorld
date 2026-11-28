import { ICompra } from 'app/shared/model/compra.model';
import { IProducto } from 'app/shared/model/producto.model';

export interface IDetalleCompra {
  id?: number;
  cantidad?: number;
  precioCompra?: number;
  compra?: ICompra;
  producto?: IProducto;
}

export const defaultValue: Readonly<IDetalleCompra> = {};
