import { Edit, Trash2, Calendar, Clock } from 'lucide-react';
import { format } from 'date-fns';

const TaskCard = ({ task, onEdit, onDelete, onStatusChange }) => {
  const getPriorityBadge = (priority) => {
    const badges = {
      LOW: 'badge badge-low',
      MEDIUM: 'badge badge-medium',
      HIGH: 'badge badge-high',
      URGENT: 'badge badge-urgent',
    };
    return badges[priority] || 'badge badge-low';
  };

  const getStatusBadge = (status) => {
    const badges = {
      TODO: 'badge badge-todo',
      IN_PROGRESS: 'badge badge-in-progress',
      COMPLETED: 'badge badge-completed',
    };
    return badges[status] || 'badge badge-todo';
  };

  return (
    <div className="card hover:shadow-xl transition-shadow duration-200">
      <div className="flex items-start justify-between mb-3">
        <div className="flex-1">
          <h3 className="text-lg font-semibold text-text-primary mb-2">{task.title}</h3>
          {task.description && (
            <p className="text-text-secondary text-sm mb-3 line-clamp-2">
              {task.description}
            </p>
          )}
        </div>
        <div className="flex gap-2 ml-4">
          <button
            onClick={() => onEdit(task)}
            className="p-2 text-text-secondary hover:text-accent hover:bg-dark-secondary rounded-lg transition-colors"
          >
            <Edit size={18} />
          </button>
          <button
            onClick={() => onDelete(task.id)}
            className="p-2 text-text-secondary hover:text-danger hover:bg-dark-secondary rounded-lg transition-colors"
          >
            <Trash2 size={18} />
          </button>
        </div>
      </div>

      <div className="flex flex-wrap gap-2 mb-3">
        <span className={getPriorityBadge(task.priority)}>
          {task.priority}
        </span>
        <span className={getStatusBadge(task.status)}>
          {task.status.replace('_', ' ')}
        </span>
        {task.category && (
          <span className="badge bg-purple-500/20 text-purple-400">
            {task.category}
          </span>
        )}
      </div>

      <div className="flex items-center gap-4 text-sm text-text-secondary mb-3">
        {task.dueDate && (
          <div className="flex items-center gap-1">
            <Calendar size={16} />
            <span>{format(new Date(task.dueDate), 'MMM dd, yyyy')}</span>
          </div>
        )}
        {task.estimatedTime && (
          <div className="flex items-center gap-1">
            <Clock size={16} />
            <span>{task.estimatedTime}</span>
          </div>
        )}
      </div>

      {task.tags && task.tags.length > 0 && (
        <div className="flex flex-wrap gap-2 mb-3">
          {task.tags.map((tag, index) => (
            <span
              key={index}
              className="px-2 py-1 text-xs bg-dark-secondary text-text-secondary rounded"
            >
              #{tag}
            </span>
          ))}
        </div>
      )}

      <div className="flex items-center gap-2">
        <input
          type="checkbox"
          checked={task.completed || task.status === 'COMPLETED'}
          onChange={(e) => {
            const newStatus = e.target.checked ? 'COMPLETED' : 'TODO';
            onStatusChange(task.id, newStatus);
          }}
          className="w-4 h-4 rounded accent-accent"
        />
        <span className="text-sm text-text-secondary">
          Mark as {task.completed ? 'incomplete' : 'complete'}
        </span>
      </div>
    </div>
  );
};

export default TaskCard;
