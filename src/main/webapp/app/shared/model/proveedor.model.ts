import dayjs from 'dayjs';

export interface IProveedor {
  id?: number;
  nombre?: string;
  direccion?: string;
  telefono?: string;
  email?: string;
  fechaRegistro?: dayjs.Dayjs;
}

export const defaultValue: Readonly<IProveedor> = {};
