import dayjs from 'dayjs';

import { IProveedor } from 'app/shared/model/proveedor.model';
import { IUser } from 'app/shared/model/user.model';

export interface ICompra {
  id?: number;
  fechaCompra?: dayjs.Dayjs;
  total?: number;
  usuario?: IUser | null;
  proveedor?: IProveedor | null;
}

export const defaultValue: Readonly<ICompra> = {};
