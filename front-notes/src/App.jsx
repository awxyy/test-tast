import React, { useEffect, useState } from 'react';
import { useTranslation } from 'react-i18next';
import useNoteStore from './store';
import './i18n';
import './App.css';

function App() {
  const { t, i18n } = useTranslation();
  const { notes, fetchNotes, addNote, removeNote, editNote } = useNoteStore();
  
  const [form, setForm] = useState({ id: null, title: '', content: '' });

  useEffect(() => {
    fetchNotes();
  }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!form.title.trim()) return;

    if (form.id) {
      await editNote(form.id, { title: form.title, text: form.content });
    } else {
      await addNote(form.title, form.content);
    }
    
    setForm({ id: null, title: '', content: '' });
  };

  const handleEdit = (note) => {
    setForm({
      id: note.id,
      title: note.title,
      content: note.text
    });
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  return (
    <div className="container">
      <header>
        <h1>{t('title')}</h1>
        <button 
          className="lang-btn" 
          onClick={() => i18n.changeLanguage(i18n.language === 'uk' ? 'en' : 'uk')}
        >
          {i18n.language.toUpperCase()}
        </button>
      </header>

      <form onSubmit={handleSubmit} className="note-form">
        <input 
          placeholder={t('t_placeholder')} 
          value={form.title} 
          onChange={e => setForm({...form, title: e.target.value})} 
          required
        />
        <textarea 
          placeholder={t('c_placeholder')} 
          value={form.content} 
          onChange={e => setForm({...form, content: e.target.value})} 
        />
        <button type="submit" className="submit-btn">
          {form.id ? t('save') : t('add')}
        </button>
        {form.id && (
          <button type="button" className="cancel-btn" onClick={() => setForm({ id: null, title: '', content: '' })}>
            Скасувати
          </button>
        )}
      </form>

      <div className="notes-list">
        {notes.length === 0 ? (
          <p className="empty-msg">Нотаток поки немає</p>
        ) : (
          notes.map(n => (
            <div key={n.id} className="note-card">
              <div className="note-content">
                <h3>{n.title}</h3>
                <p>{n.text}</p>
              </div>
              <div className="card-actions">
                <button className="edit-btn" onClick={() => handleEdit(n)}>
                  {t('edit')}
                </button>
                <button className="del-btn" onClick={() => removeNote(n.id)}>
                  {t('del')}
                </button>
              </div>
            </div>
          ))
        )}
      </div>
    </div>
  );
}

export default App;