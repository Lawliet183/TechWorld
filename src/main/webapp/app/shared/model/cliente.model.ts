import dayjs from 'dayjs';

export interface ICliente {
  id?: number;
  nombre?: string;
  direccion?: string;
  telefono?: string;
  email?: string;
  fechaRegistro?: dayjs.Dayjs;
}

export const defaultValue: Readonly<ICliente> = {};
