import dayjs from 'dayjs';

import { ICliente } from 'app/shared/model/cliente.model';
import { IUser } from 'app/shared/model/user.model';

export interface IVenta {
  id?: number;
  fechaVenta?: dayjs.Dayjs;
  total?: number;
  usuario?: IUser | null;
  cliente?: ICliente | null;
}

export const defaultValue: Readonly<IVenta> = {};
