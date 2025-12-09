# Task Management System - Frontend

## Technology Stack
- React 18+
- Vite
- React Router v6
- Tailwind CSS
- Axios
- React Hook Form
- Yup (validation)
- React Hot Toast
- Lucide React (icons)
- Date-fns

## Prerequisites
- Node.js 18+ 
- npm or yarn

## Setup Instructions

### 1. Install Dependencies
```bash
cd frontend
npm install
```

### 2. Start Development Server
```bash
npm run dev
```

The application will start on `http://localhost:3000`

### 3. Build for Production
```bash
npm run build
```

## Project Structure
```
frontend/
├── src/
│   ├── components/      # Reusable components
│   ├── contexts/        # React contexts
│   ├── pages/           # Page components
│   ├── services/        # API services
│   ├── hooks/           # Custom hooks
│   ├── utils/           # Utility functions
│   ├── App.jsx          # Main app component
│   ├── main.jsx         # Entry point
│   └── index.css        # Global styles
├── public/              # Static assets
└── package.json
```

## API Configuration
The frontend is configured to proxy API requests to `http://localhost:8080` (backend server).
Make sure the backend is running before starting the frontend.
