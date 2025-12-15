const express = require('express');
const cors = require('cors');
const bodyParser = require('body-parser');
const sqlite3 = require('sqlite3').verbose();
const { v4: uuidv4 } = require('uuid');

const app = express();
const PORT = process.env.PORT || 3000;

// Middleware
app.use(cors());
app.use(bodyParser.json());

// Database setup
const db = new sqlite3.Database('./notes.db', (err) => {
    if (err) {
        console.error('Error connecting to database:', err);
    } else {
        console.log('Connected to SQLite database');
        initializeDatabase();
    }
});

function initializeDatabase() {
    db.run(`
        CREATE TABLE IF NOT EXISTS notes (
            id TEXT PRIMARY KEY,
            title TEXT NOT NULL,
            content TEXT,
            timestamp DATETIME DEFAULT CURRENT_TIMESTAMP
        )
    `);
}

// ========== ROUTES ==========

// 1. GET /api/notes - Get all notes
app.get('/api/notes', (req, res) => {
    db.all('SELECT * FROM notes ORDER BY timestamp DESC', [], (err, rows) => {
        if (err) {
            res.status(500).json({ error: err.message });
            return;
        }
        res.json(rows);
    });
});

// 2. GET /api/notes/:id - Get single note
app.get('/api/notes/:id', (req, res) => {
    const id = req.params.id;
    db.get('SELECT * FROM notes WHERE id = ?', [id], (err, row) => {
        if (err) {
            res.status(500).json({ error: err.message });
            return;
        }
        if (!row) {
            res.status(404).json({ error: 'Note not found' });
            return;
        }
        res.json(row);
    });
});

// 3. POST /api/notes - Create new note
app.post('/api/notes', (req, res) => {
    const { title, content } = req.body;
    const id = uuidv4();
    
    if (!title) {
        res.status(400).json({ error: 'Title is required' });
        return;
    }
    
    db.run(
        'INSERT INTO notes (id, title, content) VALUES (?, ?, ?)',
        [id, title, content],
        function(err) {
            if (err) {
                res.status(500).json({ error: err.message });
                return;
            }
            res.status(201).json({
                id: id,
                title: title,
                content: content,
                message: 'Note created successfully'
            });
        }
    );
});

// 4. PUT /api/notes/:id - Update note
app.put('/api/notes/:id', (req, res) => {
    const id = req.params.id;
    const { title, content } = req.body;
    
    if (!title) {
        res.status(400).json({ error: 'Title is required' });
        return;
    }
    
    db.run(
        'UPDATE notes SET title = ?, content = ? WHERE id = ?',
        [title, content, id],
        function(err) {
            if (err) {
                res.status(500).json({ error: err.message });
                return;
            }
            if (this.changes === 0) {
                res.status(404).json({ error: 'Note not found' });
                return;
            }
            res.json({
                id: id,
                title: title,
                content: content,
                message: 'Note updated successfully'
            });
        }
    );
});

// 5. DELETE /api/notes/:id - Delete note
app.delete('/api/notes/:id', (req, res) => {
    const id = req.params.id;
    
    db.run('DELETE FROM notes WHERE id = ?', [id], function(err) {
        if (err) {
            res.status(500).json({ error: err.message });
            return;
        }
        if (this.changes === 0) {
            res.status(404).json({ error: 'Note not found' });
            return;
        }
        res.json({ message: 'Note deleted successfully' });
    });
});

// 6. Health check
app.get('/api/health', (req, res) => {
    res.json({ 
        status: 'OK',
        service: 'Notes API',
        version: '1.0.0',
        timestamp: new Date().toISOString()
    });
});

// Start server
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`API Endpoint: http://localhost:${PORT}/api`);
});