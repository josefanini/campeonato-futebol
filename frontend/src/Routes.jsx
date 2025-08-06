// src/Routes.jsx
import React from 'react';
import { Route, Routes } from 'react-router-dom';

import DashboardPage from './pages/DashboardPage';
import TimesListPage from './pages/TimesListPage';
import JogadoresListPage from './pages/JogadoresListPage';
import CampeonatosListPage from './pages/CampeonatosListPage';

function AppRoutes() {
  return (
    <Routes>
      <Route path="/" element={<DashboardPage />} />
      <Route path="/times" element={<TimesListPage />} />
      <Route path="/jogadores" element={<JogadoresListPage />} />
      <Route path="/campeonatos" element={<CampeonatosListPage />} />
    </Routes>
  );
}

export default AppRoutes;