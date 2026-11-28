import dayjs from 'dayjs';

import { IProveedor } from 'app/shared/model/proveedor.model';

export interface ICompra {
  id?: number;
  fechaCompra?: dayjs.Dayjs;
  total?: number;
  proveedor?: IProveedor | null;
}

export const defaultValue: Readonly<ICompra> = {};
