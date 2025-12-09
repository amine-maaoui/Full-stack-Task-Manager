/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {
      colors: {
        'dark-primary': '#1a1d29',
        'dark-secondary': '#242837',
        'dark-card': '#2d3142',
        'accent': '#4c6ef5',
        'success': '#51cf66',
        'warning': '#ffd43b',
        'danger': '#ff6b6b',
        'text-primary': '#ffffff',
        'text-secondary': '#a0a6b1',
      },
    },
  },
  plugins: [],
}
