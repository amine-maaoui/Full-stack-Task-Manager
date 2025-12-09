import { useEffect, useState } from 'react';
import { settingsService } from '../../services/settingsService';
import toast from 'react-hot-toast';

const DisplaySettings = () => {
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
      await settingsService.updateDisplaySettings(updatedSettings);
      toast.success('Settings updated');
    } catch (error) {
      toast.error('Failed to update settings');
      fetchSettings();
    }
  };

  if (loading) return <div className="text-text-primary">Loading...</div>;

  return (
    <div>
      <h2 className="text-2xl font-bold text-text-primary mb-6">Display Settings</h2>
      <div className="space-y-6">
        <SettingGroup
          label="Theme"
          options={['LIGHT', 'DARK', 'AUTO', 'CUSTOM']}
          value={settings?.theme}
          onChange={(value) => updateSetting('theme', value)}
        />
        <SettingGroup
          label="Font Size"
          options={['SMALL', 'MEDIUM', 'LARGE']}
          value={settings?.fontSize}
          onChange={(value) => updateSetting('fontSize', value)}
        />
        <SettingGroup
          label="View Mode"
          options={['COMPACT', 'COMFORTABLE']}
          value={settings?.viewMode}
          onChange={(value) => updateSetting('viewMode', value)}
        />
        <SettingGroup
          label="Task Layout"
          options={['GRID', 'LIST', 'KANBAN']}
          value={settings?.taskLayout}
          onChange={(value) => updateSetting('taskLayout', value)}
        />
        <SettingGroup
          label="Sidebar Position"
          options={['LEFT', 'RIGHT']}
          value={settings?.sidebarPosition}
          onChange={(value) => updateSetting('sidebarPosition', value)}
        />
      </div>
    </div>
  );
};

const SettingGroup = ({ label, options, value, onChange }) => {
  return (
    <div>
      <label className="block text-sm font-medium text-text-primary mb-3">{label}</label>
      <div className="flex flex-wrap gap-2">
        {options.map((option) => (
          <button
            key={option}
            onClick={() => onChange(option)}
            className={`px-4 py-2 rounded-lg transition-colors ${
              value === option
                ? 'bg-accent text-white'
                : 'bg-dark-secondary text-text-secondary hover:bg-dark-card'
            }`}
          >
            {option}
          </button>
        ))}
      </div>
    </div>
  );
};

export default DisplaySettings;
