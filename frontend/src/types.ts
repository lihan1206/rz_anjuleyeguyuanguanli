export type ApiEnvelope<T> = {
  code: number;
  message: string;
  data: T;
  timestamp: number;
};

export type PageResult<T> = {
  records: T[];
  total: number;
  page: number;
  size: number;
};

export type Option = {
  id: number;
  label: string;
};

export type UserInfo = {
  id: number;
  username: string;
  displayName: string;
  role: string;
};

export type LoginResponse = {
  token: string;
  user: UserInfo;
};

export type Employee = {
  id: number;
  employeeNo: string;
  name: string;
  department: string;
  position: string;
  phone?: string;
  email?: string;
  status: string;
  statusLabel: string;
  hireDate?: string;
  remark?: string;
  createdAt: string;
};

export type Contract = {
  id: number;
  employeeId: number;
  employeeName: string;
  contractNo: string;
  startDate: string;
  endDate: string;
  status: string;
  statusLabel: string;
  signedAt?: string;
  remark?: string;
  createdAt: string;
};

export type Salary = {
  id: number;
  employeeId: number;
  employeeName: string;
  baseSalary: string;
  allowance: string;
  bonus: string;
  deduction: string;
  totalSalary: string;
  payMonth: string;
  remark?: string;
  createdAt: string;
};

export type Attendance = {
  id: number;
  employeeId: number;
  employeeName: string;
  attendDate: string;
  status: string;
  statusLabel: string;
  source?: string;
  remark?: string;
  createdAt: string;
};

export type HousingSubsidy = {
  id: number;
  employeeId: number;
  employeeName: string;
  amount: string;
  month: string;
  status: string;
  statusLabel: string;
  remark?: string;
  createdAt: string;
};

export type EmployeeDetail = {
  employee: Employee;
  contracts: Contract[];
  salaries: Salary[];
  attendances: Attendance[];
  subsidies: HousingSubsidy[];
};

export type Summary = {
  employeeCount: number;
  activeEmployeeCount: number;
  expiringContractCount: number;
  presentCount: number;
  attendanceCount: number;
  housingPendingCount: number;
  totalSalaryAmount: string;
  departmentDistribution: { label: string; value: number }[];
  attendanceDistribution: { label: string; value: number }[];
  salaryTrend: { month: string; value: number }[];
};

