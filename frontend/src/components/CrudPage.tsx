import { useEffect, useMemo, useState } from 'react';
import {
  Button,
  DatePicker,
  Drawer,
  Form,
  Input,
  InputNumber,
  Modal,
  Select,
  Space,
  Table,
  message
} from 'antd';
import type { ColumnsType } from 'antd/es/table';
import dayjs, { Dayjs } from 'dayjs';
import { ExclamationCircleOutlined, PlusOutlined, SearchOutlined } from '@ant-design/icons';

type FieldType = 'input' | 'number' | 'select' | 'date' | 'month' | 'textarea';

export type CrudField = {
  name: string;
  label: string;
  type?: FieldType;
  required?: boolean;
  options?: { label: string; value: string | number }[];
  placeholder?: string;
  span?: number;
  min?: number;
  max?: number;
};

type CrudPageProps<T extends Record<string, unknown>> = {
  title: string;
  subtitle?: string;
  columns: ColumnsType<T>;
  fields: CrudField[];
  searchFields?: CrudField[];
  loadData: (params: Record<string, unknown>) => Promise<{ records: T[]; total: number }>;
  createItem: (payload: Record<string, unknown>) => Promise<unknown>;
  updateItem: (id: number, payload: Record<string, unknown>) => Promise<unknown>;
  deleteItem: (id: number) => Promise<void>;
  getId: (row: T) => number;
  initialValues?: Record<string, unknown>;
  onCreateSuccess?: () => void;
  onUpdateSuccess?: () => void;
};

const normalizeValues = (values: Record<string, unknown>) => {
  const payload: Record<string, unknown> = {};
  Object.entries(values).forEach(([key, value]) => {
    if (dayjs.isDayjs(value)) {
      payload[key] = (value as Dayjs).format('YYYY-MM-DD');
      return;
    }
    payload[key] = value;
  });
  return payload;
};

const fieldSpan = (field: CrudField) => field.span ?? 8;

export function CrudPage<T extends Record<string, unknown>>(props: CrudPageProps<T>) {
  const {
    title,
    subtitle,
    columns,
    fields,
    searchFields = [],
    loadData,
    createItem,
    updateItem,
    deleteItem,
    getId,
    initialValues,
    onCreateSuccess,
    onUpdateSuccess
  } = props;

  const [form] = Form.useForm();
  const [searchForm] = Form.useForm();
  const [open, setOpen] = useState(false);
  const [editing, setEditing] = useState<T | null>(null);
  const [loading, setLoading] = useState(false);
  const [saving, setSaving] = useState(false);
  const [rows, setRows] = useState<T[]>([]);
  const [total, setTotal] = useState(0);
  const [page, setPage] = useState(1);
  const [pageSize, setPageSize] = useState(10);

  const titleText = editing ? `编辑${title}` : `新增${title}`;

  const load = async (currentPage = page, currentSize = pageSize, searchValues?: Record<string, unknown>) => {
    setLoading(true);
    try {
      const params = {
        page: currentPage,
        size: currentSize,
        ...searchValues
      };
      const result = await loadData(params);
      setRows(result.records);
      setTotal(result.total);
      setPage(currentPage);
      setPageSize(currentSize);
    } catch (error) {
      message.error((error as Error).message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    void load();
  }, []);

  const searchBar = useMemo(() => {
    if (!searchFields.length) {
      return null;
    }
    return (
      <Form form={searchForm} layout="inline" onFinish={(values) => void load(1, pageSize, values)}>
        {searchFields.map((field) => (
          <Form.Item key={field.name} name={field.name} label={field.label}>
            {renderField(field)}
          </Form.Item>
        ))}
        <Space>
          <Button type="primary" htmlType="submit" icon={<SearchOutlined />}>
            查询
          </Button>
          <Button
            onClick={() => {
              searchForm.resetFields();
              void load(1, pageSize, {});
            }}
          >
            重置
          </Button>
        </Space>
      </Form>
    );
  }, [pageSize, searchFields, searchForm]);

  const openCreate = () => {
    setEditing(null);
    form.resetFields();
    form.setFieldsValue(initialValues || {});
    setOpen(true);
  };

  const openEdit = (row: T) => {
    setEditing(row);
    const values: Record<string, unknown> = {};
    fields.forEach((field) => {
      const value = row[field.name];
      if (field.type === 'date' || field.type === 'month') {
        values[field.name] = value ? dayjs(String(value)) : undefined;
      } else {
        values[field.name] = value;
      }
    });
    form.setFieldsValue(values);
    setOpen(true);
  };

  const submit = async () => {
    try {
      const values = await form.validateFields();
      const payload = normalizeValues(values);
      setSaving(true);
      if (editing) {
        await updateItem(getId(editing), payload);
        message.success(`${title}修改成功`);
        onUpdateSuccess?.();
      } else {
        await createItem(payload);
        message.success(`${title}新增成功`);
        onCreateSuccess?.();
      }
      setOpen(false);
      await load();
    } catch (error) {
      if (error instanceof Error) {
        message.error(error.message);
      }
    } finally {
      setSaving(false);
    }
  };

  const handleDelete = (row: T) => {
    Modal.confirm({
      title: `确认删除这条${title}吗？`,
      icon: <ExclamationCircleOutlined />,
      content: '删除后数据将立即从数据库移除，无法恢复。',
      okText: '确认删除',
      cancelText: '取消',
      okButtonProps: { danger: true },
      onOk: async () => {
        await deleteItem(getId(row));
        message.success(`${title}已删除`);
        await load();
      }
    });
  };

  return (
    <div className="page-card" style={{ padding: 20 }}>
      <div className="page-title">
        <div>
          <h1>{title}</h1>
          {subtitle ? <p>{subtitle}</p> : null}
        </div>
        <Button type="primary" icon={<PlusOutlined />} onClick={openCreate}>
          新增{title}
        </Button>
      </div>

      <div className="section-gap" style={{ marginBottom: 16 }}>
        {searchBar}
      </div>

      <Table<T>
        rowKey={(record) => String(getId(record))}
        columns={[
          ...columns,
          {
            title: '操作',
            key: 'actions',
            fixed: 'right',
            width: 180,
            render: (_, record) => (
              <Space>
                <Button type="link" onClick={() => openEdit(record)}>
                  编辑
                </Button>
                <Button type="link" danger onClick={() => handleDelete(record)}>
                  删除
                </Button>
              </Space>
            )
          }
        ]}
        dataSource={rows}
        loading={loading}
        scroll={{ x: 1100 }}
        pagination={{
          current: page,
          pageSize,
          total,
          showSizeChanger: true,
          onChange: (nextPage, nextPageSize) => void load(nextPage, nextPageSize || 10, searchForm.getFieldsValue())
        }}
      />

      <Drawer
        open={open}
        onClose={() => setOpen(false)}
        width={560}
        title={titleText}
        destroyOnClose
        extra={
          <Space>
            <Button onClick={() => setOpen(false)}>取消</Button>
            <Button type="primary" loading={saving} onClick={() => void submit()}>
              保存
            </Button>
          </Space>
        }
      >
        <Form form={form} layout="vertical" initialValues={initialValues} preserve={false}>
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(12, 1fr)', gap: 16 }}>
            {fields.map((field) => (
              <div key={field.name} style={{ gridColumn: `span ${fieldSpan(field)}` }}>
                <Form.Item
                  name={field.name}
                  label={field.label}
                  rules={field.required ? [{ required: true, message: `${field.label}不能为空` }] : undefined}
                >
                  {renderField(field)}
                </Form.Item>
              </div>
            ))}
          </div>
        </Form>
      </Drawer>
    </div>
  );
}

function renderField(field: CrudField) {
  switch (field.type) {
    case 'number':
      return <InputNumber style={{ width: '100%' }} min={field.min} max={field.max} placeholder={field.placeholder} />;
    case 'select':
      return (
        <Select
          placeholder={field.placeholder}
          options={field.options}
          allowClear={!field.required}
        />
      );
    case 'date':
      return <DatePicker style={{ width: '100%' }} placeholder={field.placeholder} />;
    case 'month':
      return <DatePicker style={{ width: '100%' }} picker="month" placeholder={field.placeholder} />;
    case 'textarea':
      return <Input.TextArea rows={4} placeholder={field.placeholder} />;
    default:
      return <Input placeholder={field.placeholder} />;
  }
}

