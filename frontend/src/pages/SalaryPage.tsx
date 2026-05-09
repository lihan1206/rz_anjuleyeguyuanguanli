import { useEffect, useState } from 'react';
import { message } from 'antd';
import type { ColumnsType } from 'antd/es/table';
import { CrudPage } from '../components/CrudPage';
import { employeeApi, salaryApi } from '../api/module';
import type { Employee, Option, Salary } from '../types';

export function SalaryPage() {
  const [employeeOptions, setEmployeeOptions] = useState<Option[]>([]);
  const employeeSelectOptions = employeeOptions.map((item) => ({ label: item.label, value: item.id }));

  useEffect(() => {
    void employeeApi.options().then(setEmployeeOptions).catch((error) => message.error((error as Error).message));
  }, []);

  const columns: ColumnsType<Salary> = [
    { title: '员工', dataIndex: 'employeeName', width: 120 },
    { title: '基础工资', dataIndex: 'baseSalary', width: 120 },
    { title: '补贴', dataIndex: 'allowance', width: 100 },
    { title: '奖金', dataIndex: 'bonus', width: 100 },
    { title: '扣款', dataIndex: 'deduction', width: 100 },
    { title: '总工资', dataIndex: 'totalSalary', width: 120 },
    { title: '发薪月份', dataIndex: 'payMonth', width: 120 }
  ];

  return (
    <CrudPage<Salary>
      title="薪资"
      subtitle="维护员工薪资结构并自动计算总额"
      columns={columns}
      fields={[
        { name: 'employeeId', label: '员工', type: 'select', required: true, span: 12, options: employeeSelectOptions },
        { name: 'baseSalary', label: '基础工资', type: 'number', required: true, span: 12, min: 0 },
        { name: 'allowance', label: '补贴', type: 'number', required: true, span: 12, min: 0 },
        { name: 'bonus', label: '奖金', type: 'number', required: true, span: 12, min: 0 },
        { name: 'deduction', label: '扣款', type: 'number', required: true, span: 12, min: 0 },
        { name: 'payMonth', label: '发薪月份', type: 'month', required: true, span: 12 },
        { name: 'remark', label: '备注', type: 'textarea', span: 24 }
      ]}
      searchFields={[
        { name: 'employeeId', label: '员工', type: 'select', span: 12, options: employeeSelectOptions }
      ]}
      loadData={(params) => salaryApi.page(params) as Promise<{ records: Salary[]; total: number }>}
      createItem={(data) => salaryApi.create(data)}
      updateItem={(id, data) => salaryApi.update(id, data)}
      deleteItem={(id) => salaryApi.remove(id)}
      getId={(row) => row.id}
    />
  );
}
