import dayjs from 'dayjs';

import { ICliente } from 'app/shared/model/cliente.model';

export interface IVenta {
  id?: number;
  fechaVenta?: dayjs.Dayjs;
  total?: number;
  cliente?: ICliente | null;
}

export const defaultValue: Readonly<IVenta> = {};
