import { Button, Form, Input, message } from 'antd';
import { useNavigate } from 'react-router-dom';
import { authApi } from '../api/module';
import type { LoginResponse } from '../types';

export function LoginPage() {
  const navigate = useNavigate();

  const onFinish = async (values: { username: string; password: string }) => {
    try {
      const result = (await authApi.login(values.username, values.password)) as LoginResponse;
      localStorage.setItem('anjuleye_token', result.token);
      localStorage.setItem('anjuleye_user', JSON.stringify(result.user));
      message.success('登录成功');
      navigate('/', { replace: true });
    } catch (error) {
      message.error((error as Error).message);
    }
  };

  return (
    <div className="login-page">
      <section className="login-visual">
        <div>
          <div style={{ fontSize: 14, opacity: 0.85, marginBottom: 12 }}>安居乐业雇员管理系统</div>
          <h1>让员工住得安心，干得放心。</h1>
          <p>
            系统围绕员工、合同、薪资、考勤和住房补贴五大核心链路展开，所有数据都来自真实数据库，
            并支持容器化一键部署。
          </p>
        </div>
       
      </section>
      <section className="login-panel">
        <div className="login-card">
          <h2>欢迎登录</h2>
          <div className="sub">请输入账号和密码进入管理后台</div>
          <Form layout="vertical" onFinish={onFinish} requiredMark={false}>
            <Form.Item name="username" label="账号" rules={[{ required: true, message: '请输入账号' }]}>
              <Input size="large" placeholder="请输入账号" autoComplete="username" />
            </Form.Item>
            <Form.Item name="password" label="密码" rules={[{ required: true, message: '请输入密码' }]}>
              <Input.Password size="large" placeholder="请输入密码" autoComplete="current-password" />
            </Form.Item>
            <Button type="primary" htmlType="submit" size="large" block>
              立即登录
            </Button>
          </Form>
        </div>
      </section>
    </div>
  );
}

