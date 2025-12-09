import { useEffect, useState } from 'react';
import { useAuth } from '../contexts/AuthContext';
import { taskService } from '../services/taskService';
import { CheckSquare, Clock, CheckCircle2, AlertCircle } from 'lucide-react';
import toast from 'react-hot-toast';

const Dashboard = () => {
  const { user } = useAuth();
  const [statistics, setStatistics] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchStatistics = async () => {
      try {
        const data = await taskService.getStatistics();
        setStatistics(data);
      } catch (error) {
        toast.error('Failed to load statistics');
      } finally {
        setLoading(false);
      }
    };

    fetchStatistics();
  }, []);

  const statCards = [
    {
      title: 'Active Tasks',
      value: statistics?.inProgressTasks || 0,
      icon: Clock,
      color: 'text-blue-400',
      bgColor: 'bg-blue-500/20',
    },
    {
      title: 'Pending Tasks',
      value: statistics?.pendingTasks || 0,
      icon: CheckSquare,
      color: 'text-yellow-400',
      bgColor: 'bg-yellow-500/20',
    },
    {
      title: 'Completed Tasks',
      value: statistics?.completedTasks || 0,
      icon: CheckCircle2,
      color: 'text-green-400',
      bgColor: 'bg-green-500/20',
    },
    {
      title: 'Total Tasks',
      value: statistics?.totalTasks || 0,
      icon: AlertCircle,
      color: 'text-purple-400',
      bgColor: 'bg-purple-500/20',
    },
  ];

  if (loading) {
    return (
      <div className="p-8">
        <div className="text-text-primary">Loading...</div>
      </div>
    );
  }

  return (
    <div className="p-8">
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-text-primary mb-2">
          Welcome back, {user?.username}!
        </h1>
        <p className="text-text-secondary">Here's an overview of your tasks</p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-8">
        {statCards.map((stat, index) => {
          const Icon = stat.icon;
          return (
            <div key={index} className="card">
              <div className="flex items-center justify-between">
                <div>
                  <p className="text-text-secondary text-sm mb-1">{stat.title}</p>
                  <p className="text-3xl font-bold text-text-primary">{stat.value}</p>
                </div>
                <div className={`p-3 rounded-lg ${stat.bgColor}`}>
                  <Icon size={24} className={stat.color} />
                </div>
              </div>
            </div>
          );
        })}
      </div>

      {/* Priority Statistics */}
      <div className="card mb-8">
        <h2 className="text-xl font-bold text-text-primary mb-4">Tasks by Priority</h2>
        <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
          <div className="text-center p-4 bg-dark-secondary rounded-lg">
            <p className="text-text-secondary text-sm mb-1">Low</p>
            <p className="text-2xl font-bold text-text-primary">
              {statistics?.lowPriorityTasks || 0}
            </p>
          </div>
          <div className="text-center p-4 bg-dark-secondary rounded-lg">
            <p className="text-text-secondary text-sm mb-1">Medium</p>
            <p className="text-2xl font-bold text-text-primary">
              {statistics?.mediumPriorityTasks || 0}
            </p>
          </div>
          <div className="text-center p-4 bg-dark-secondary rounded-lg">
            <p className="text-text-secondary text-sm mb-1">High</p>
            <p className="text-2xl font-bold text-text-primary">
              {statistics?.highPriorityTasks || 0}
            </p>
          </div>
          <div className="text-center p-4 bg-dark-secondary rounded-lg">
            <p className="text-text-secondary text-sm mb-1">Urgent</p>
            <p className="text-2xl font-bold text-text-primary">
              {statistics?.urgentPriorityTasks || 0}
            </p>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
