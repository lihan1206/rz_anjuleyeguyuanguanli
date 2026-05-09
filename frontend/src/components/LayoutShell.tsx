import { Layout, Menu, Button, Dropdown, Space, Avatar } from 'antd';
import {
  BarChartOutlined,
  HomeOutlined,
  LogoutOutlined,
  MenuFoldOutlined,
  MenuUnfoldOutlined,
  TeamOutlined,
  SolutionOutlined,
  DollarOutlined,
  CalendarOutlined,
  BankOutlined
} from '@ant-design/icons';
import { useLocation, useNavigate } from 'react-router-dom';
import { useMemo, useState } from 'react';

const { Sider, Header, Content } = Layout;

const menuItems = [
  { key: '/', icon: <HomeOutlined />, label: '总览' },
  { key: '/employees', icon: <TeamOutlined />, label: '员工管理' },
  { key: '/contracts', icon: <SolutionOutlined />, label: '合同管理' },
  { key: '/salaries', icon: <DollarOutlined />, label: '薪资管理' },
  { key: '/attendances', icon: <CalendarOutlined />, label: '考勤管理' },
  { key: '/housing-subsidies', icon: <BankOutlined />, label: '住房补贴' },
  { key: '/reports', icon: <BarChartOutlined />, label: '统计报表' }
];

export function LayoutShell({ children }: { children: React.ReactNode }) {
  const [collapsed, setCollapsed] = useState(false);
  const navigate = useNavigate();
  const location = useLocation();
  const user = useMemo(() => JSON.parse(localStorage.getItem('anjuleye_user') || 'null'), []);

  const logout = () => {
    localStorage.removeItem('anjuleye_token');
    localStorage.removeItem('anjuleye_user');
    navigate('/login', { replace: true });
  };

  return (
    <Layout className="app-shell">
      <Sider trigger={null} collapsible collapsed={collapsed} width={260} className="app-sider">
        <div className="brand">
          <div className="brand-title">{collapsed ? '安居乐业' : '安居乐业雇员管理系统'}</div>
          {!collapsed && <div className="brand-subtitle">住得安心，干得放心</div>}
        </div>
        <Menu
          theme="dark"
          mode="inline"
          selectedKeys={[location.pathname === '/dashboard' ? '/' : location.pathname]}
          items={menuItems}
          onClick={({ key }) => navigate(key)}
          style={{ background: 'transparent', borderInlineEnd: 0 }}
        />
      </Sider>

      <Layout className="workspace-layout">
        <Header className="workspace-header">
          <Space style={{ width: '100%', justifyContent: 'space-between' }}>
            <Button
              type="text"
              icon={collapsed ? <MenuUnfoldOutlined /> : <MenuFoldOutlined />}
              onClick={() => setCollapsed((value) => !value)}
            />
            <Space>
              <Dropdown
                menu={{
                  items: [{ key: 'logout', label: '退出登录', icon: <LogoutOutlined /> }],
                  onClick: ({ key }) => {
                    if (key === 'logout') logout();
                  }
                }}
              >
                <Space className="user-chip">
                  <Avatar size={32} style={{ background: '#0f766e' }}>
                    {user?.displayName?.[0] || '管'}
                  </Avatar>
                  <div className="user-meta">
                    <div className="user-name">{user?.displayName || '系统用户'}</div>
                    <div className="user-role">{user?.role || '未登录'}</div>
                  </div>
                </Space>
              </Dropdown>
            </Space>
          </Space>
        </Header>
        <Content className="workspace-content page-scene">{children}</Content>
      </Layout>
    </Layout>
  );
}
