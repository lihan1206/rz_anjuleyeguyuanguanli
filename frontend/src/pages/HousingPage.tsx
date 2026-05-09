import { useEffect, useState } from 'react';
import { message } from 'antd';
import type { ColumnsType } from 'antd/es/table';
import { CrudPage } from '../components/CrudPage';
import { employeeApi, housingApi } from '../api/module';
import type { HousingSubsidy, Option } from '../types';

const statusOptions = [
  { label: '已发放', value: 'PAID' },
  { label: '未发放', value: 'PENDING' }
];

export function HousingPage() {
  const [employeeOptions, setEmployeeOptions] = useState<Option[]>([]);
  const employeeSelectOptions = employeeOptions.map((item) => ({ label: item.label, value: item.id }));

  useEffect(() => {
    void employeeApi.options().then(setEmployeeOptions).catch((error) => message.error((error as Error).message));
  }, []);

  const columns: ColumnsType<HousingSubsidy> = [
    { title: '员工', dataIndex: 'employeeName', width: 120 },
    { title: '月份', dataIndex: 'month', width: 120 },
    { title: '金额', dataIndex: 'amount', width: 120 },
    { title: '状态', dataIndex: 'statusLabel', width: 100 },
    { title: '备注', dataIndex: 'remark' }
  ];

  return (
    <CrudPage<HousingSubsidy>
      title="住房补贴"
      subtitle="记录员工住房补贴申请、发放情况和金额"
      columns={columns}
      fields={[
        { name: 'employeeId', label: '员工', type: 'select', required: true, span: 12, options: employeeSelectOptions },
        { name: 'amount', label: '金额', type: 'number', required: true, span: 12, min: 0 },
        { name: 'month', label: '月份', type: 'month', required: true, span: 12 },
        { name: 'status', label: '状态', type: 'select', required: true, span: 12, options: statusOptions },
        { name: 'remark', label: '备注', type: 'textarea', span: 24 }
      ]}
      searchFields={[
        { name: 'employeeId', label: '员工', type: 'select', span: 12, options: employeeSelectOptions }
      ]}
      loadData={(params) => housingApi.page(params) as Promise<{ records: HousingSubsidy[]; total: number }>}
      createItem={(data) => housingApi.create(data)}
      updateItem={(id, data) => housingApi.update(id, data)}
      deleteItem={(id) => housingApi.remove(id)}
      getId={(row) => row.id}
    />
  );
}
