import { Card, Col, Row, Statistic, Table } from 'antd';
import { useEffect, useState } from 'react';
import { reportApi } from '../api/module';
import type { Summary } from '../types';
import { ResponsiveContainer, BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, LineChart, Line } from 'recharts';

export function ReportsPage() {
  const [summary, setSummary] = useState<Summary | null>(null);

  useEffect(() => {
    void reportApi.summary().then(setSummary);
  }, []);

  if (!summary) {
    return <Card loading className="page-card" style={{ minHeight: 420 }} />;
  }

  return (
    <div style={{ display: 'grid', gap: 16 }}>
      <Row gutter={[16, 16]}>
        <Col xs={24} md={6}>
          <Card className="stat-card">
            <Statistic title="员工总数" value={summary.employeeCount} suffix="人" />
          </Card>
        </Col>
        <Col xs={24} md={6}>
          <Card className="stat-card">
            <Statistic title="在职员工" value={summary.activeEmployeeCount} suffix="人" />
          </Card>
        </Col>
        <Col xs={24} md={6}>
          <Card className="stat-card">
            <Statistic title="总薪资支出" value={summary.totalSalaryAmount} />
          </Card>
        </Col>
        <Col xs={24} md={6}>
          <Card className="stat-card">
            <Statistic title="考勤总记录" value={summary.attendanceCount} suffix="条" />
          </Card>
        </Col>
      </Row>

      <Row gutter={[16, 16]}>
        <Col xs={24} lg={12}>
          <Card title="部门分布" className="page-card">
            <div style={{ height: 300 }}>
              <ResponsiveContainer>
                <BarChart data={summary.departmentDistribution}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="label" />
                  <YAxis />
                  <Tooltip />
                  <Bar dataKey="value" fill="#0f766e" radius={[12, 12, 0, 0]} />
                </BarChart>
              </ResponsiveContainer>
            </div>
          </Card>
        </Col>
        <Col xs={24} lg={12}>
          <Card title="薪资趋势" className="page-card">
            <div style={{ height: 300 }}>
              <ResponsiveContainer>
                <LineChart data={summary.salaryTrend}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="month" />
                  <YAxis />
                  <Tooltip />
                  <Line type="monotone" dataKey="value" stroke="#0f766e" strokeWidth={3} />
                </LineChart>
              </ResponsiveContainer>
            </div>
          </Card>
        </Col>
      </Row>

      <Card title="考勤状态统计" className="page-card">
        <Table
          rowKey="label"
          dataSource={summary.attendanceDistribution}
          columns={[
            { title: '状态', dataIndex: 'label' },
            { title: '数量', dataIndex: 'value' }
          ]}
          pagination={false}
          size="small"
        />
      </Card>
    </div>
  );
}

