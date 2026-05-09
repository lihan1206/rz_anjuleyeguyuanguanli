import { CrudPage } from '../components/CrudPage';
import { contractApi, employeeApi } from '../api/module';
import type { Contract, Option } from '../types';
import { useEffect, useState } from 'react';
import { message } from 'antd';
import type { ColumnsType } from 'antd/es/table';

const statusOptions = [
  { label: '生效', value: 'ACTIVE' },
  { label: '到期', value: 'EXPIRED' },
  { label: '终止', value: 'TERMINATED' }
];

export function ContractPage() {
  const [employeeOptions, setEmployeeOptions] = useState<Option[]>([]);
  const employeeSelectOptions = employeeOptions.map((item) => ({ label: item.label, value: item.id }));

  useEffect(() => {
    void employeeApi.options().then(setEmployeeOptions).catch((error) => message.error((error as Error).message));
  }, []);

  const columns: ColumnsType<Contract> = [
    { title: '合同编号', dataIndex: 'contractNo', width: 160 },
    { title: '员工', dataIndex: 'employeeName', width: 120 },
    { title: '开始日期', dataIndex: 'startDate', width: 120 },
    { title: '结束日期', dataIndex: 'endDate', width: 120 },
    { title: '状态', dataIndex: 'statusLabel', width: 100 }
  ];

  return (
    <CrudPage<Contract>
      title="合同"
      subtitle="管理劳动合同、到期时间和合同状态"
      columns={columns}
      fields={[
        { name: 'employeeId', label: '员工', type: 'select', required: true, span: 12, options: employeeSelectOptions },
        { name: 'contractNo', label: '合同编号', required: true, span: 12 },
        { name: 'startDate', label: '开始日期', type: 'date', required: true, span: 12 },
        { name: 'endDate', label: '结束日期', type: 'date', required: true, span: 12 },
        { name: 'status', label: '状态', type: 'select', required: true, span: 12, options: statusOptions },
        { name: 'signedAt', label: '签订日期', type: 'date', span: 12 },
        { name: 'remark', label: '备注', type: 'textarea', span: 24 }
      ]}
      searchFields={[
        { name: 'employeeId', label: '员工', type: 'select', span: 12, options: employeeSelectOptions }
      ]}
      loadData={(params) => contractApi.page(params) as Promise<{ records: Contract[]; total: number }>}
      createItem={(data) => contractApi.create(data)}
      updateItem={(id, data) => contractApi.update(id, data)}
      deleteItem={(id) => contractApi.remove(id)}
      getId={(row) => row.id}
    />
  );
}
