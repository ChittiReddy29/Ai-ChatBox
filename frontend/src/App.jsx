import React, { useState } from 'react';
import './index.css';
import Dashboard from './pages/Dashboard';
import VendorList from './pages/VendorList';
import AIChat from './pages/AIChat';

function App() {
  const [activeTab, setActiveTab] = useState('dashboard');

  return (
    <div className="app-container">
      <nav className="sidebar">
        <h2>DMU SUPPLY CHAIN AI</h2>
        <div className={`nav-link ${activeTab === 'dashboard' ? 'active' : ''}`} onClick={() => setActiveTab('dashboard')}>
          Analytics Dashboard
        </div>
        <div className={`nav-link ${activeTab === 'vendors' ? 'active' : ''}`} onClick={() => setActiveTab('vendors')}>
          Vendor Management
        </div>
        <div className={`nav-link ${activeTab === 'chat' ? 'active' : ''}`} onClick={() => setActiveTab('chat')}>
          AI Procurement Copilot
        </div>
        <div style={{ marginTop: 'auto', opacity: 0.5, fontSize: '0.8rem' }}>
          Role: Admin (Spring Security)
        </div>
      </nav>

      <main className="main-content">
        {activeTab === 'dashboard' && <Dashboard />}
        {activeTab === 'vendors' && <VendorList />}
        {activeTab === 'chat' && <AIChat />}
      </main>
    </div>
  );
}

export default App;
