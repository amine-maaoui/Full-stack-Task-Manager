import { useEffect, useState } from 'react';
import { settingsService } from '../../services/settingsService';
import toast from 'react-hot-toast';

const ProductivitySettings = () => {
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
      await settingsService.updateProductivitySettings(updatedSettings);
      toast.success('Settings updated');
    } catch (error) {
      toast.error('Failed to update settings');
      fetchSettings();
    }
  };

  if (loading) return <div className="text-text-primary">Loading...</div>;

  return (
    <div>
      <h2 className="text-2xl font-bold text-text-primary mb-6">Productivity Settings</h2>
      <div className="space-y-6">
        <div>
          <label className="block text-sm font-medium text-text-primary mb-2">
            Default Task Priority
          </label>
          <select
            value={settings?.defaultTaskPriority}
            onChange={(e) => updateSetting('defaultTaskPriority', e.target.value)}
            className="input"
          >
            <option value="LOW">Low</option>
            <option value="MEDIUM">Medium</option>
            <option value="HIGH">High</option>
          </select>
        </div>

        <div>
          <label className="block text-sm font-medium text-text-primary mb-2">
            Default Task Category
          </label>
          <input
            type="text"
            value={settings?.defaultTaskCategory || ''}
            onChange={(e) => updateSetting('defaultTaskCategory', e.target.value)}
            className="input"
            placeholder="General"
          />
        </div>

        <ToggleSetting
          label="Auto-archive Completed Tasks"
          value={settings?.autoArchiveCompletedTasks}
          onChange={(value) => updateSetting('autoArchiveCompletedTasks', value)}
        />

        {settings?.autoArchiveCompletedTasks && (
          <div>
            <label className="block text-sm font-medium text-text-primary mb-2">
              Archive After (days): {settings?.autoArchiveDays || 30}
            </label>
            <input
              type="range"
              min="1"
              max="90"
              value={settings?.autoArchiveDays || 30}
              onChange={(e) => updateSetting('autoArchiveDays', parseInt(e.target.value))}
              className="w-full"
            />
          </div>
        )}

        <ToggleSetting
          label="Working Hours"
          value={settings?.workingHours}
          onChange={(value) => updateSetting('workingHours', value)}
        />

        <ToggleSetting
          label="Break Reminders"
          value={settings?.breakReminders}
          onChange={(value) => updateSetting('breakReminders', value)}
        />

        <ToggleSetting
          label="Focus Mode"
          value={settings?.focusMode}
          onChange={(value) => updateSetting('focusMode', value)}
        />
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

export default ProductivitySettings;
