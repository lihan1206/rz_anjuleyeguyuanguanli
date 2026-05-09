import { Drawer, Descriptions, Table, Tabs, Tag, Space, Skeleton } from 'antd';
import type { EmployeeDetail } from '../types';
import type { ColumnsType } from 'antd/es/table';

type Props = {
  open: boolean;
  loading: boolean;
  detail?: EmployeeDetail | null;
  onClose: () => void;
};

export function EmployeeDetailDrawer({ open, loading, detail, onClose }: Props) {
  const employee = detail?.employee;

  const contractColumns: ColumnsType<EmployeeDetail['contracts'][number]> = [
    { title: '合同编号', dataIndex: 'contractNo' },
    { title: '起始日期', dataIndex: 'startDate' },
    { title: '结束日期', dataIndex: 'endDate' },
    {
      title: '状态',
      dataIndex: 'statusLabel',
      render: (value: string) => <Tag color={value === '生效' ? 'green' : value === '到期' ? 'gold' : 'red'}>{value}</Tag>
    }
  ];

  const salaryColumns: ColumnsType<EmployeeDetail['salaries'][number]> = [
    { title: '发薪月份', dataIndex: 'payMonth' },
    { title: '总额', dataIndex: 'totalSalary' },
    { title: '备注', dataIndex: 'remark' }
  ];

  const attendanceColumns: ColumnsType<EmployeeDetail['attendances'][number]> = [
    { title: '日期', dataIndex: 'attendDate' },
    {
      title: '状态',
      dataIndex: 'statusLabel',
      render: (value: string) => <Tag color={value === '出勤' ? 'green' : value === '请假' ? 'gold' : 'red'}>{value}</Tag>
    },
    { title: '来源', dataIndex: 'source' },
    { title: '备注', dataIndex: 'remark' }
  ];

  const subsidyColumns: ColumnsType<EmployeeDetail['subsidies'][number]> = [
    { title: '月份', dataIndex: 'month' },
    { title: '金额', dataIndex: 'amount' },
    {
      title: '状态',
      dataIndex: 'statusLabel',
      render: (value: string) => <Tag color={value === '已发放' ? 'green' : 'gold'}>{value}</Tag>
    }
  ];

  return (
    <Drawer open={open} onClose={onClose} width={980} title="员工详情" destroyOnClose>
      {loading ? (
        <Skeleton active paragraph={{ rows: 8 }} />
      ) : employee ? (
        <>
          <Descriptions bordered column={2} size="small">
            <Descriptions.Item label="工号">{employee.employeeNo}</Descriptions.Item>
            <Descriptions.Item label="姓名">{employee.name}</Descriptions.Item>
            <Descriptions.Item label="部门">{employee.department}</Descriptions.Item>
            <Descriptions.Item label="岗位">{employee.position}</Descriptions.Item>
            <Descriptions.Item label="联系方式">{employee.phone || '-'}</Descriptions.Item>
            <Descriptions.Item label="邮箱">{employee.email || '-'}</Descriptions.Item>
            <Descriptions.Item label="状态">{employee.statusLabel}</Descriptions.Item>
            <Descriptions.Item label="入职日期">{employee.hireDate || '-'}</Descriptions.Item>
            <Descriptions.Item label="备注" span={2}>
              {employee.remark || '-'}
            </Descriptions.Item>
          </Descriptions>

          <Tabs
            className="section-gap"
            items={[
              {
                key: 'contracts',
                label: `合同（${detail?.contracts.length || 0}）`,
                children: <Table rowKey="id" columns={contractColumns} dataSource={detail?.contracts || []} pagination={false} />
              },
              {
                key: 'salaries',
                label: `薪资（${detail?.salaries.length || 0}）`,
                children: <Table rowKey="id" columns={salaryColumns} dataSource={detail?.salaries || []} pagination={false} />
              },
              {
                key: 'attendances',
                label: `考勤（${detail?.attendances.length || 0}）`,
                children: <Table rowKey="id" columns={attendanceColumns} dataSource={detail?.attendances || []} pagination={false} />
              },
              {
                key: 'subsidies',
                label: `补贴（${detail?.subsidies.length || 0}）`,
                children: <Table rowKey="id" columns={subsidyColumns} dataSource={detail?.subsidies || []} pagination={false} />
              }
            ]}
          />
        </>
      ) : (
        <div>未找到员工数据</div>
      )}
    </Drawer>
  );
}

