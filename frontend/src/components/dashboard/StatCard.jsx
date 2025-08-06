// src/components/dashboard/StatCard.jsx
import React from 'react';
import Card from '../ui/Card'; // Importe o Card que acabamos de criar

const StatCard = ({ title, value, icon }) => {
  return (
    <Card className="flex flex-col items-center justify-center text-center">
      <div className="text-4xl mb-3 text-secondary-neon drop-shadow-neon">
        {icon} {/* Use emojis ou ícones SVG/Font Awesome */}
      </div>
      <h3 className="text-lg text-text-light font-semibold mb-1">{title}</h3>
      <p className="text-5xl font-bold text-primary-neon leading-tight">
        {value}
      </p>
    </Card>
  );
};

export default StatCard;