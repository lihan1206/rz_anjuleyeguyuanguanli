import { useEffect, useState } from 'react';
import { message } from 'antd';
import type { ColumnsType } from 'antd/es/table';
import { CrudPage } from '../components/CrudPage';
import { attendanceApi, employeeApi } from '../api/module';
import type { Attendance, Option } from '../types';

const statusOptions = [
  { label: '出勤', value: 'PRESENT' },
  { label: '请假', value: 'LEAVE' },
  { label: '旷工', value: 'ABSENT' }
];

export function AttendancePage() {
  const [employeeOptions, setEmployeeOptions] = useState<Option[]>([]);
  const employeeSelectOptions = employeeOptions.map((item) => ({ label: item.label, value: item.id }));

  useEffect(() => {
    void employeeApi.options().then(setEmployeeOptions).catch((error) => message.error((error as Error).message));
  }, []);

  const columns: ColumnsType<Attendance> = [
    { title: '员工', dataIndex: 'employeeName', width: 120 },
    { title: '日期', dataIndex: 'attendDate', width: 120 },
    { title: '状态', dataIndex: 'statusLabel', width: 100 },
    { title: '来源', dataIndex: 'source', width: 120 },
    { title: '备注', dataIndex: 'remark' }
  ];

  return (
    <CrudPage<Attendance>
      title="考勤"
      subtitle="支持手动录入出勤、请假和旷工记录"
      columns={columns}
      fields={[
        { name: 'employeeId', label: '员工', type: 'select', required: true, span: 12, options: employeeSelectOptions },
        { name: 'attendDate', label: '考勤日期', type: 'date', required: true, span: 12 },
        { name: 'status', label: '状态', type: 'select', required: true, span: 12, options: statusOptions },
        { name: 'source', label: '来源', span: 12, placeholder: '例如：手动录入' },
        { name: 'remark', label: '备注', type: 'textarea', span: 24 }
      ]}
      searchFields={[
        { name: 'employeeId', label: '员工', type: 'select', span: 12, options: employeeSelectOptions }
      ]}
      loadData={(params) => attendanceApi.page(params) as Promise<{ records: Attendance[]; total: number }>}
      createItem={(data) => attendanceApi.create(data)}
      updateItem={(id, data) => attendanceApi.update(id, data)}
      deleteItem={(id) => attendanceApi.remove(id)}
      getId={(row) => row.id}
    />
  );
}
