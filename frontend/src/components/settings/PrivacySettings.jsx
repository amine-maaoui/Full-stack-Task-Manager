import { useEffect, useState } from 'react';
import { settingsService } from '../../services/settingsService';
import { userService } from '../../services/userService';
import { useAuth } from '../../contexts/AuthContext';
import toast from 'react-hot-toast';

const PrivacySettings = () => {
  const { logout } = useAuth();
  const [settings, setSettings] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchSettings();
  }, []);

  const fetchSettings = async () => {
    try {
      const data = await settingsService.getSettings();
      setSettings(data);
    } catch (error) {
      toast.error('Failed to load settings');
    } finally {
      setLoading(false);
    }
  };

  const updateSetting = async (key, value) => {
    const updatedSettings = { ...settings, [key]: value };
    setSettings(updatedSettings);
    try {
      await settingsService.updatePrivacySettings(updatedSettings);
      toast.success('Settings updated');
    } catch (error) {
      toast.error('Failed to update settings');
      fetchSettings();
    }
  };

  const handleDeleteAccount = async () => {
    if (!window.confirm('Are you sure? This action cannot be undone!')) return;
    
    try {
      await userService.deleteAccount();
      toast.success('Account deleted successfully');
      logout();
    } catch (error) {
      toast.error('Failed to delete account');
    }
  };

  if (loading) return <div className="text-text-primary">Loading...</div>;

  return (
    <div>
      <h2 className="text-2xl font-bold text-text-primary mb-6">Privacy Settings</h2>
      <div className="space-y-6">
        <div>
          <label className="block text-sm font-medium text-text-primary mb-2">
            Profile Visibility
          </label>
          <select
            value={settings?.profileVisibility}
            onChange={(e) => updateSetting('profileVisibility', e.target.value)}
            className="input"
          >
            <option value="PUBLIC">Public</option>
            <option value="PRIVATE">Private</option>
          </select>
        </div>

        <div>
          <label className="block text-sm font-medium text-text-primary mb-2">
            Default Task Sharing
          </label>
          <select
            value={settings?.defaultTaskSharing}
            onChange={(e) => updateSetting('defaultTaskSharing', e.target.value)}
            className="input"
          >
            <option value="PUBLIC">Public</option>
            <option value="PRIVATE">Private</option>
          </select>
        </div>

        <div className="pt-6 border-t border-dark-secondary">
          <h3 className="text-lg font-semibold text-text-primary mb-4">Export Data</h3>
          <div className="space-y-2">
            <button className="btn btn-secondary">Export as JSON</button>
            <button className="btn btn-secondary">Export Tasks as CSV</button>
          </div>
        </div>

        <div className="pt-6 border-t border-dark-secondary">
          <h3 className="text-lg font-semibold text-danger mb-4">Danger Zone</h3>
          <button
            onClick={handleDeleteAccount}
            className="btn btn-danger"
          >
            Delete Account
          </button>
        </div>
      </div>
    </div>
  );
};

export default PrivacySettings;
