import { IProveedor } from 'app/shared/model/proveedor.model';

export interface IProducto {
  id?: number;
  nombre?: string;
  descripcion?: string | null;
  precioCompra?: number;
  porcentajeGanancia?: number;
  precioVenta?: number;
  stock?: number;
  stockMinimo?: number;
  proveedor?: IProveedor;
}

export const defaultValue: Readonly<IProducto> = {};
