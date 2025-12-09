import { useEffect, useState } from 'react';
import { adminService } from '../services/adminService';
import { Edit, Trash2 } from 'lucide-react';
import toast from 'react-hot-toast';

const AdminUsers = () => {
  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchUsers();
  }, []);

  const fetchUsers = async () => {
    try {
      const data = await adminService.getAllUsers();
      setUsers(data);
    } catch (error) {
      toast.error('Failed to load users');
    } finally {
      setLoading(false);
    }
  };

  const handleDeleteUser = async (id) => {
    if (!window.confirm('Are you sure you want to delete this user?')) return;
    
    try {
      await adminService.deleteUser(id);
      toast.success('User deleted successfully');
      fetchUsers();
    } catch (error) {
      toast.error('Failed to delete user');
    }
  };

  if (loading) return <div className="p-8 text-text-primary">Loading...</div>;

  return (
    <div className="p-8">
      <h1 className="text-3xl font-bold text-text-primary mb-6">User Management</h1>

      <div className="card overflow-x-auto">
        <table className="w-full">
          <thead>
            <tr className="border-b border-dark-secondary">
              <th className="text-left py-3 px-4 text-text-primary font-semibold">Name</th>
              <th className="text-left py-3 px-4 text-text-primary font-semibold">Email</th>
              <th className="text-left py-3 px-4 text-text-primary font-semibold">Username</th>
              <th className="text-left py-3 px-4 text-text-primary font-semibold">Role</th>
              <th className="text-left py-3 px-4 text-text-primary font-semibold">Status</th>
              <th className="text-left py-3 px-4 text-text-primary font-semibold">Actions</th>
            </tr>
          </thead>
          <tbody>
            {users.map((user) => (
              <tr key={user.id} className="border-b border-dark-secondary hover:bg-dark-secondary">
                <td className="py-3 px-4 text-text-primary">{user.username}</td>
                <td className="py-3 px-4 text-text-secondary">{user.email}</td>
                <td className="py-3 px-4 text-text-secondary">{user.username}</td>
                <td className="py-3 px-4">
                  <span
                    className={`badge ${
                      user.role === 'ADMIN' ? 'bg-purple-500/20 text-purple-400' : 'bg-blue-500/20 text-blue-400'
                    }`}
                  >
                    {user.role}
                  </span>
                </td>
                <td className="py-3 px-4">
                  <span
                    className={`badge ${
                      user.emailVerified
                        ? 'bg-green-500/20 text-green-400'
                        : 'bg-yellow-500/20 text-yellow-400'
                    }`}
                  >
                    {user.emailVerified ? 'Verified' : 'Not Verified'}
                  </span>
                </td>
                <td className="py-3 px-4">
                  <div className="flex gap-2">
                    <button
                      className="p-2 text-text-secondary hover:text-accent hover:bg-dark-card rounded-lg transition-colors"
                    >
                      <Edit size={18} />
                    </button>
                    <button
                      onClick={() => handleDeleteUser(user.id)}
                      className="p-2 text-text-secondary hover:text-danger hover:bg-dark-card rounded-lg transition-colors"
                    >
                      <Trash2 size={18} />
                    </button>
                  </div>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default AdminUsers;
