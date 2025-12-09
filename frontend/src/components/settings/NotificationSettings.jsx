import { useEffect, useState } from 'react';
import { settingsService } from '../../services/settingsService';
import toast from 'react-hot-toast';

const NotificationSettings = () => {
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
      await settingsService.updateNotificationSettings(updatedSettings);
      toast.success('Settings updated');
    } catch (error) {
      toast.error('Failed to update settings');
      fetchSettings();
    }
  };

  if (loading) return <div className="text-text-primary">Loading...</div>;

  return (
    <div>
      <h2 className="text-2xl font-bold text-text-primary mb-6">Notification Settings</h2>
      <div className="space-y-6">
        <ToggleSetting
          label="Email Notifications"
          value={settings?.emailNotifications}
          onChange={(value) => updateSetting('emailNotifications', value)}
        />
        <ToggleSetting
          label="Push Notifications"
          value={settings?.pushNotifications}
          onChange={(value) => updateSetting('pushNotifications', value)}
        />
        <ToggleSetting
          label="Task Reminders"
          value={settings?.taskReminders}
          onChange={(value) => updateSetting('taskReminders', value)}
        />
        <ToggleSetting
          label="Daily Digest"
          value={settings?.dailyDigest}
          onChange={(value) => updateSetting('dailyDigest', value)}
        />
        <ToggleSetting
          label="Weekly Summary"
          value={settings?.weeklySummary}
          onChange={(value) => updateSetting('weeklySummary', value)}
        />
        <ToggleSetting
          label="Do Not Disturb"
          value={settings?.doNotDisturb}
          onChange={(value) => updateSetting('doNotDisturb', value)}
        />
        <div>
          <label className="block text-sm font-medium text-text-primary mb-2">
            Notification Sound
          </label>
          <select
            value={settings?.notificationSound || 'Default'}
            onChange={(e) => updateSetting('notificationSound', e.target.value)}
            className="input"
          >
            <option value="Default">Default</option>
            <option value="Soft">Soft</option>
            <option value="Loud">Loud</option>
            <option value="None">None</option>
          </select>
        </div>
      </div>
    </div>
  );
};

const ToggleSetting = ({ label, value, onChange }) => {
  return (
    <div className="flex items-center justify-between py-2">
      <span className="text-text-primary">{label}</span>
      <button
        onClick={() => onChange(!value)}
        className={`relative inline-flex h-6 w-11 items-center rounded-full transition-colors ${
          value ? 'bg-accent' : 'bg-dark-secondary'
        }`}
      >
        <span
          className={`inline-block h-4 w-4 transform rounded-full bg-white transition-transform ${
            value ? 'translate-x-6' : 'translate-x-1'
          }`}
        />
      </button>
    </div>
  );
};

export default NotificationSettings;
