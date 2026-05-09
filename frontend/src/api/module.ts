import { del, get, post, put } from './client';
import type {
  Attendance,
  Contract,
  Employee,
  EmployeeDetail,
  HousingSubsidy,
  LoginResponse,
  PageResult,
  Salary,
  Summary,
  Option
} from '../types';

export const authApi = {
  login: (username: string, password: string) => post<LoginResponse>('/auth/login', { username, password })
};

export const employeeApi = {
  page: (params: unknown) => get<PageResult<Employee>>('/employees', params),
  options: () => get<Option[]>('/employees/options'),
  detail: (id: number) => get<EmployeeDetail>(`/employees/${id}`),
  create: (data: unknown) => post<Employee>('/employees', data),
  update: (id: number, data: unknown) => put<Employee>(`/employees/${id}`, data),
  remove: (id: number) => del<void>(`/employees/${id}`)
};

export const contractApi = {
  page: (params: unknown) => get<PageResult<Contract>>('/contracts', params),
  create: (data: unknown) => post<Contract>('/contracts', data),
  update: (id: number, data: unknown) => put<Contract>(`/contracts/${id}`, data),
  remove: (id: number) => del<void>(`/contracts/${id}`)
};

export const salaryApi = {
  page: (params: unknown) => get<PageResult<Salary>>('/salaries', params),
  create: (data: unknown) => post<Salary>('/salaries', data),
  update: (id: number, data: unknown) => put<Salary>(`/salaries/${id}`, data),
  remove: (id: number) => del<void>(`/salaries/${id}`)
};

export const attendanceApi = {
  page: (params: unknown) => get<PageResult<Attendance>>('/attendances', params),
  create: (data: unknown) => post<Attendance>('/attendances', data),
  update: (id: number, data: unknown) => put<Attendance>(`/attendances/${id}`, data),
  remove: (id: number) => del<void>(`/attendances/${id}`)
};

export const housingApi = {
  page: (params: unknown) => get<PageResult<HousingSubsidy>>('/housing-subsidies', params),
  create: (data: unknown) => post<HousingSubsidy>('/housing-subsidies', data),
  update: (id: number, data: unknown) => put<HousingSubsidy>(`/housing-subsidies/${id}`, data),
  remove: (id: number) => del<void>(`/housing-subsidies/${id}`)
};

export const reportApi = {
  summary: () => get<Summary>('/reports/summary')
};

