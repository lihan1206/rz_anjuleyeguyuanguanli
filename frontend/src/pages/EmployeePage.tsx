import { Button, Space, Tag, message } from 'antd';
import type { ColumnsType } from 'antd/es/table';
import { useEffect, useState } from 'react';
import { CrudPage } from '../components/CrudPage';
import { EmployeeDetailDrawer } from '../components/EmployeeDetailDrawer';
import { employeeApi } from '../api/module';
import type { Employee, EmployeeDetail, Option } from '../types';

const statusOptions = [
  { label: '在职', value: 'ACTIVE' },
  { label: '离职', value: 'LEFT' },
  { label: '试用期', value: 'PROBATION' },
  { label: '休假', value: 'LEAVE' }
];

export function EmployeePage() {
  const [detailOpen, setDetailOpen] = useState(false);
  const [detailLoading, setDetailLoading] = useState(false);
  const [detail, setDetail] = useState<EmployeeDetail | null>(null);
  const [employeeOptions, setEmployeeOptions] = useState<Option[]>([]);

  useEffect(() => {
    void employeeApi.options().then(setEmployeeOptions).catch((error) => message.error((error as Error).message));
  }, []);

  const columns: ColumnsType<Employee> = [
    { title: '工号', dataIndex: 'employeeNo', width: 120 },
    { title: '姓名', dataIndex: 'name', width: 120 },
    { title: '部门', dataIndex: 'department', width: 120 },
    { title: '岗位', dataIndex: 'position', width: 140 },
    { title: '联系方式', dataIndex: 'phone', width: 140 },
    { title: '状态', dataIndex: 'statusLabel', width: 100, render: (value: string) => <Tag color={value === '在职' ? 'green' : 'gold'}>{value}</Tag> },
    { title: '入职日期', dataIndex: 'hireDate', width: 120 }
  ];

  const openDetail = async (id: number) => {
    setDetailOpen(true);
    setDetailLoading(true);
    try {
      setDetail(await employeeApi.detail(id));
    } catch (error) {
      message.error((error as Error).message);
    } finally {
      setDetailLoading(false);
    }
  };

  return (
    <>
      <CrudPage<Employee>
        title="员工"
        subtitle="管理员工基础信息，并查看关联合同、薪资、考勤和住房补贴"
        columns={[
          ...columns,
          {
            title: '操作',
            key: 'ops',
            fixed: 'right',
            width: 160,
            render: (_, record) => (
              <Space>
                <Button type="link" onClick={() => void openDetail(record.id)}>
                  详情
                </Button>
              </Space>
            )
          }
        ]}
        fields={[
          { name: 'employeeNo', label: '工号', required: true, span: 12, placeholder: '请输入工号' },
          { name: 'name', label: '姓名', required: true, span: 12, placeholder: '请输入姓名' },
          { name: 'department', label: '部门', required: true, span: 12, placeholder: '请输入部门' },
          { name: 'position', label: '岗位', required: true, span: 12, placeholder: '请输入岗位' },
          { name: 'phone', label: '联系方式', span: 12, placeholder: '请输入手机号' },
          { name: 'email', label: '邮箱', span: 12, placeholder: '请输入邮箱' },
          { name: 'status', label: '状态', type: 'select', required: true, span: 12, options: statusOptions },
          { name: 'hireDate', label: '入职日期', type: 'date', span: 12 },
          { name: 'remark', label: '备注', type: 'textarea', span: 24, placeholder: '请输入备注' }
        ]}
        searchFields={[
          { name: 'keyword', label: '关键词', span: 12, placeholder: '姓名、工号、部门或岗位' },
          { name: 'status', label: '状态', type: 'select', span: 12, options: statusOptions }
        ]}
        loadData={(params) => employeeApi.page(params) as Promise<{ records: Employee[]; total: number }>}
        createItem={(data) => employeeApi.create(data)}
        updateItem={(id, data) => employeeApi.update(id, data)}
        deleteItem={(id) => employeeApi.remove(id)}
        getId={(row) => row.id}
      />

      <EmployeeDetailDrawer open={detailOpen} loading={detailLoading} detail={detail} onClose={() => setDetailOpen(false)} />
    </>
  );
}

