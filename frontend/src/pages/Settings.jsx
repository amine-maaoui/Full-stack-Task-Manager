import { useState } from 'react';
import { Settings as SettingsIcon, Bell, Eye, Lock, Zap } from 'lucide-react';
import ProfileSettings from '../components/settings/ProfileSettings';
import NotificationSettings from '../components/settings/NotificationSettings';
import DisplaySettings from '../components/settings/DisplaySettings';
import PrivacySettings from '../components/settings/PrivacySettings';
import ProductivitySettings from '../components/settings/ProductivitySettings';

const Settings = () => {
  const [activeTab, setActiveTab] = useState('profile');

  const tabs = [
    { id: 'profile', label: 'Profile', icon: SettingsIcon },
    { id: 'notifications', label: 'Notifications', icon: Bell },
    { id: 'display', label: 'Display', icon: Eye },
    { id: 'privacy', label: 'Privacy', icon: Lock },
    { id: 'productivity', label: 'Productivity', icon: Zap },
  ];

  const renderContent = () => {
    switch (activeTab) {
      case 'profile':
        return <ProfileSettings />;
      case 'notifications':
        return <NotificationSettings />;
      case 'display':
        return <DisplaySettings />;
      case 'privacy':
        return <PrivacySettings />;
      case 'productivity':
        return <ProductivitySettings />;
      default:
        return <ProfileSettings />;
    }
  };

  return (
    <div className="p-8">
      <h1 className="text-3xl font-bold text-text-primary mb-6">Settings</h1>

      <div className="flex flex-col md:flex-row gap-6">
        <aside className="w-full md:w-64">
          <div className="card p-0">
            <nav className="space-y-1 p-2">
              {tabs.map((tab) => {
                const Icon = tab.icon;
                return (
                  <button
                    key={tab.id}
                    onClick={() => setActiveTab(tab.id)}
                    className={`
                      w-full flex items-center gap-3 px-4 py-3 rounded-lg transition-colors duration-200
                      ${activeTab === tab.id
                        ? 'bg-accent text-white'
                        : 'text-text-secondary hover:bg-dark-secondary hover:text-text-primary'
                      }
                    `}
                  >
                    <Icon size={20} />
                    <span className="font-medium">{tab.label}</span>
                  </button>
                );
              })}
            </nav>
          </div>
        </aside>

        <main className="flex-1">
          <div className="card">{renderContent()}</div>
        </main>
      </div>
    </div>
  );
};

export default Settings;
