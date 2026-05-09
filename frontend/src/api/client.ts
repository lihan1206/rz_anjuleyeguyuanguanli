import axios, { AxiosError } from 'axios';
import type { ApiEnvelope } from '../types';

const baseURL = import.meta.env.VITE_API_BASE || '/api';

export const api = axios.create({
  baseURL,
  timeout: 20000
});

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('anjuleye_token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

api.interceptors.response.use(
  (response) => {
    const envelope = response.data as ApiEnvelope<unknown>;
    if (envelope && typeof envelope.code === 'number') {
      if (envelope.code !== 0) {
        return Promise.reject(new Error(envelope.message || '请求失败'));
      }
      return envelope.data;
    }
    return response.data;
  },
  (error: AxiosError<{ message?: string }>) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('anjuleye_token');
      localStorage.removeItem('anjuleye_user');
      window.location.href = '/login';
      return Promise.reject(new Error('登录已过期，请重新登录'));
    }
    return Promise.reject(new Error(error.response?.data?.message || error.message || '网络请求失败'));
  }
);

export async function get<T>(url: string, params?: unknown) {
  return api.get(url, { params }) as Promise<T>;
}

export async function post<T>(url: string, data?: unknown) {
  return api.post(url, data) as Promise<T>;
}

export async function put<T>(url: string, data?: unknown) {
  return api.put(url, data) as Promise<T>;
}

export async function del<T>(url: string) {
  return api.delete(url) as Promise<T>;
}
