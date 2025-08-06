// src/components/ui/Card.jsx
import React from 'react';

const Card = ({ children, className = '' }) => {
  return (
    <div
      className={`
        bg-gray-900 bg-opacity-70 backdrop-blur-md
        border border-solid border-gray-700 border-opacity-50
        rounded-lg
        shadow-lg shadow-blue-500/20 // Um brilho sutil
        p-6
        relative
        overflow-hidden
        ${className}
      `}
    >
      {/* Opcional: Adicione linhas de grade sutis ou outros detalhes futurísticos */}
      {/* <div className="absolute inset-0 z-0 opacity-10">
        <div className="absolute inset-x-0 top-0 h-px bg-gradient-to-r from-transparent via-primary-neon to-transparent animate-pulse-short"></div>
        <div className="absolute inset-y-0 left-0 w-px bg-gradient-to-b from-transparent via-primary-neon to-transparent animate-pulse-short delay-100"></div>
      </div> */}
      <div className="relative z-10">
        {children}
      </div>
    </div>
  );
};

export default Card;