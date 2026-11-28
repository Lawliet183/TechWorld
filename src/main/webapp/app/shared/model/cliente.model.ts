import dayjs from 'dayjs';

import { IUser } from 'app/shared/model/user.model';

export interface ICliente {
  id?: number;
  nombre?: string;
  direccion?: string;
  telefono?: string;
  email?: string;
  fechaRegistro?: dayjs.Dayjs;
  user?: IUser | null;
}

export const defaultValue: Readonly<ICliente> = {};
