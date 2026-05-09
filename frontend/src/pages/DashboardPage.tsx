import { Card, Col, Row, Statistic, Table, Tag } from 'antd';
import { useEffect, useState } from 'react';
import { reportApi } from '../api/module';
import type { Summary } from '../types';
import { ResponsiveContainer, BarChart, Bar, XAxis, YAxis, Tooltip, CartesianGrid, PieChart, Pie, Cell, Legend, LineChart, Line } from 'recharts';

const colors = ['#0f766e', '#14b8a6', '#22c55e', '#f59e0b', '#ef4444', '#3b82f6'];

export function DashboardPage() {
  const [summary, setSummary] = useState<Summary | null>(null);

  useEffect(() => {
    void reportApi.summary().then(setSummary);
  }, []);

  if (!summary) {
    return <Card loading className="hero-card" style={{ minHeight: 400 }} />;
  }

  const stats = [
    { title: '员工总数', value: summary.employeeCount, suffix: '人' },
    { title: '在职员工', value: summary.activeEmployeeCount, suffix: '人' },
    { title: '合同即将到期', value: summary.expiringContractCount, suffix: '份' },
    { title: '住房补贴待发放', value: summary.housingPendingCount, suffix: '条' }
  ];

  const recentColumns = [
    { title: '月份', dataIndex: 'month' },
    { title: '金额', dataIndex: 'value' }
  ];

  return (
    <div style={{ display: 'grid', gap: 16 }}>
      <div className="stats-grid">
        {stats.map((item) => (
          <Card key={item.title} className="stat-card">
            <Statistic title={item.title} value={item.value} suffix={item.suffix} />
          </Card>
        ))}
      </div>

      <Row gutter={[16, 16]}>
        <Col xs={24} lg={14}>
          <Card title="部门分布" className="page-card" extra={<Tag color="cyan">实时数据</Tag>}>
            <div style={{ width: '100%', height: 320 }}>
              <ResponsiveContainer>
                <BarChart data={summary.departmentDistribution}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="label" />
                  <YAxis />
                  <Tooltip />
                  <Bar dataKey="value" fill="#0f766e" radius={[10, 10, 0, 0]} />
                </BarChart>
              </ResponsiveContainer>
            </div>
          </Card>
        </Col>
        <Col xs={24} lg={10}>
          <Card title="考勤状态" className="page-card">
            <div style={{ width: '100%', height: 320 }}>
              <ResponsiveContainer>
                <PieChart>
                  <Pie data={summary.attendanceDistribution} dataKey="value" nameKey="label" outerRadius={110} label>
                    {summary.attendanceDistribution.map((entry, index) => (
                      <Cell key={entry.label} fill={colors[index % colors.length]} />
                    ))}
                  </Pie>
                  <Tooltip />
                  <Legend />
                </PieChart>
              </ResponsiveContainer>
            </div>
          </Card>
        </Col>
      </Row>

      <Row gutter={[16, 16]}>
        <Col xs={24} lg={14}>
          <Card title="薪资趋势" className="page-card">
            <div style={{ width: '100%', height: 320 }}>
              <ResponsiveContainer>
                <LineChart data={summary.salaryTrend}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="month" />
                  <YAxis />
                  <Tooltip />
                  <Line type="monotone" dataKey="value" stroke="#0f766e" strokeWidth={3} dot={{ r: 4 }} />
                </LineChart>
              </ResponsiveContainer>
            </div>
          </Card>
        </Col>
        <Col xs={24} lg={10}>
          <Card title="近期薪资汇总" className="page-card">
            <Table rowKey="month" columns={recentColumns as never} dataSource={summary.salaryTrend} pagination={false} size="small" />
          </Card>
        </Col>
      </Row>
    </div>
  );
}
