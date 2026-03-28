import axios from 'axios';

const API_BASE_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080';

const api = axios.create({
  baseURL: API_BASE_URL,
  withCredentials: true,
});

// Add token to requests if it exists
api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// Auth APIs
export const authAPI = {
  login: (username: string, password: string) =>
    api.post('/public/login', { userName: username, password }),
  signup: (userData: any) => api.post('/public/signUp', userData),
};

// Food APIs
export const foodAPI = {
  getAll: () => api.get('/Food/food'),
  getById: (id: number) => api.get(`/Food/food/id/${id}`),
  addFood: (data: any) => api.post('/Food/food', data),
  updateFood: (id: number, flag: boolean) =>
    api.patch(`/Food/id/${id}/${flag}`),
};

// Order APIs
export const orderAPI = {
  getAll: () => api.get('/Order/getAll'),
  getUserOrders: () => api.get('/Order/getUserAll'),
  createOrder: (data: any) => api.post('/Order', data),
  updateOrderStatus: (id: number, status: string) =>
    api.patch(`/Order/id/${id}/${status}`),
};

// Health check
export const healthAPI = {
  check: () => api.get('/public/health'),
};

export default api;
