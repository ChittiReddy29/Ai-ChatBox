import React, { useState, useEffect } from 'react';

const VendorList = () => {
    const [vendors, setVendors] = useState([]);

    useEffect(() => {
        fetch('http://localhost:8082/api/vendors')
            .then(res => res.json())
            .then(data => setVendors(data))
            .catch(() => console.log("Backend not reached for vendor list"));
    }, []);

    // Fallback data if backend is empty/down for the demo
    const displayVendors = vendors.length > 0 ? vendors : [
        { id: 1, name: 'Global Logistics', status: 'ACTIVE', performance: 9.2, aiSummary: 'Stable and high reliability.' },
        { id: 2, name: 'Fast Parts UK', status: 'ACTIVE', performance: 8.5, aiSummary: 'Good pricing but slow delivery.' },
        { id: 3, name: 'TechSupply Ltd', status: 'PENDING', performance: 0, aiSummary: 'New vendor, credentials pending AI check.' }
    ];

    return (
        <div>
            <h1 style={{ marginBottom: '2rem' }}>Vendor Management Explorer</h1>
            <div style={{ display: 'grid', gridTemplateColumns: '1fr', gap: '1rem' }}>
                {displayVendors.map(v => (
                    <div key={v.id} className="card" style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                        <div>
                            <h3 style={{ marginBottom: '0.4rem' }}>{v.name}</h3>
                            <p style={{ color: '#94a3b8', fontSize: '0.9rem' }}>{v.aiSummary || 'No AI insights available'}</p>
                        </div>
                        <div style={{ textAlign: 'right' }}>
                            <div style={{ fontSize: '1.2rem', fontWeight: 700, color: v.id === 1 ? '#10b981' : '#f59e0b' }}>
                                Score: {v.performance || 'N/A'}
                            </div>
                            <small style={{ color: '#94a3b8' }}>Status: {v.status}</small>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
};

export default VendorList;
