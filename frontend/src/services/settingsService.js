import api from './api';

export const settingsService = {
  getSettings: async () => {
    const response = await api.get('/settings');
    return response.data;
  },

  updateSettings: async (data) => {
    const response = await api.put('/settings', data);
    return response.data;
  },

  updateNotificationSettings: async (data) => {
    const response = await api.put('/settings/notifications', data);
    return response.data;
  },

  updateDisplaySettings: async (data) => {
    const response = await api.put('/settings/display', data);
    return response.data;
  },

  updatePrivacySettings: async (data) => {
    const response = await api.put('/settings/privacy', data);
    return response.data;
  },

  updateProductivitySettings: async (data) => {
    const response = await api.put('/settings/productivity', data);
    return response.data;
  },

  exportData: async () => {
    const response = await api.post('/settings/export');
    return response.data;
  },

  exportTasksCsv: async () => {
    const response = await api.post('/settings/export-csv');
    return response.data;
  },
};
