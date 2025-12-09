import React from 'react'
import ReactDOM from 'react-dom/client'
import App from './App'
import './index.css'
import { Toaster } from 'react-hot-toast'

ReactDOM.createRoot(document.getElementById('root')).render(
  <React.StrictMode>
    <App />
    <Toaster 
      position="top-right"
      toastOptions={{
        duration: 4000,
        style: {
          background: '#2d3142',
          color: '#ffffff',
          borderRadius: '8px',
        },
        success: {
          iconTheme: {
            primary: '#51cf66',
            secondary: '#ffffff',
          },
        },
        error: {
          iconTheme: {
            primary: '#ff6b6b',
            secondary: '#ffffff',
          },
        },
      }}
    />
  </React.StrictMode>,
)
