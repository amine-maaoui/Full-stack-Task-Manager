import { useEffect, useState } from 'react';
import { adminService } from '../services/adminService';
import { Users, CheckSquare } from 'lucide-react';
import toast from 'react-hot-toast';

const AdminDashboard = () => {
  const [dashboard, setDashboard] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchDashboard();
  }, []);

  const fetchDashboard = async () => {
    try {
      const data = await adminService.getDashboard();
      setDashboard(data);
    } catch (error) {
      toast.error('Failed to load dashboard');
    } finally {
      setLoading(false);
    }
  };

  if (loading) return <div className="p-8 text-text-primary">Loading...</div>;

  return (
    <div className="p-8">
      <h1 className="text-3xl font-bold text-text-primary mb-6">Admin Dashboard</h1>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-8">
        <div className="card">
          <div className="flex items-center justify-between">
            <div>
              <p className="text-text-secondary text-sm mb-1">Total Users</p>
              <p className="text-3xl font-bold text-text-primary">{dashboard?.totalUsers || 0}</p>
            </div>
            <div className="p-3 rounded-lg bg-blue-500/20">
              <Users size={24} className="text-blue-400" />
            </div>
          </div>
        </div>

        <div className="card">
          <div className="flex items-center justify-between">
            <div>
              <p className="text-text-secondary text-sm mb-1">Total Tasks</p>
              <p className="text-3xl font-bold text-text-primary">{dashboard?.totalTasks || 0}</p>
            </div>
            <div className="p-3 rounded-lg bg-green-500/20">
              <CheckSquare size={24} className="text-green-400" />
            </div>
          </div>
        </div>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        <div className="card">
          <h2 className="text-xl font-bold text-text-primary mb-4">Recent Users</h2>
          <div className="space-y-2">
            {dashboard?.recentUsers?.map((user) => (
              <div key={user.id} className="p-3 bg-dark-secondary rounded-lg">
                <p className="text-text-primary font-medium">{user.username}</p>
                <p className="text-text-secondary text-sm">{user.email}</p>
              </div>
            ))}
          </div>
        </div>

        <div className="card">
          <h2 className="text-xl font-bold text-text-primary mb-4">Recent Tasks</h2>
          <div className="space-y-2">
            {dashboard?.recentTasks?.map((task) => (
              <div key={task.id} className="p-3 bg-dark-secondary rounded-lg">
                <p className="text-text-primary font-medium">{task.title}</p>
                <p className="text-text-secondary text-sm">{task.status}</p>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
};

export default AdminDashboard;
