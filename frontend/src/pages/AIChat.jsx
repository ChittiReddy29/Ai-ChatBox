import React, { useState } from 'react';

const AIChat = () => {
    const [messages, setMessages] = useState([
        { type: 'bot', text: 'Hello! I am your AI Procurement Copilot. Ask me about your supply chain data.' }
    ]);
    const [input, setInput] = useState('');

    const handleSend = async () => {
        if (!input) return;

        const userMessage = { type: 'user', text: input };
        setMessages([...messages, userMessage]);
        setInput('');

        try {
            const response = await fetch('http://localhost:8082/api/ai/query', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ query: input }),
            });
            const data = await response.json();
            setMessages(prev => [...prev, { type: 'bot', text: data.response }]);
        } catch (error) {
            console.error('Error calling AI API:', error);
            setMessages(prev => [...prev, { type: 'bot', text: "I'm having trouble reaching the procurement server. Please ensure the backend is running on port 8082." }]);
        }
    };

    return (
        <div>
            <h1 style={{ marginBottom: '2rem' }}>AI Procurement Copilot</h1>
            <div className="card ai-glow" style={{ position: 'relative', overflow: 'hidden' }}>
                <div className="chat-box">
                    {messages.map((m, i) => (
                        <div key={i} className={`message ${m.type === 'user' ? 'user-msg' : 'bot-msg'}`}>
                            {m.text}
                        </div>
                    ))}
                </div>
                <div style={{ display: 'flex', gap: '0.5rem' }}>
                    <input
                        type="text"
                        value={input}
                        onChange={(e) => setInput(e.target.value)}
                        onKeyPress={(e) => e.key === 'Enter' && handleSend()}
                        placeholder="Ask about pending orders or vendor performance..."
                    />
                    <button className="btn-primary" onClick={handleSend}>Send</button>
                </div>
            </div>
        </div>
    );
};

export default AIChat;
