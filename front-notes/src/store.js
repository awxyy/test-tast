import { create } from 'zustand';
import { getNotes, createNote, deleteNote, updateNote } from './api';

const useNoteStore = create((set) => ({
  notes: [],
  fetchNotes: async () => {
    try {
      const res = await getNotes();
      set({ notes: res.data });
    } catch (err) {
      console.error("Помилка завантаження нотаток:", err);
    }
  },
  addNote: async (title, text) => {
    try {
      const res = await createNote({ title, text });
      set((state) => ({ notes: [...state.notes, res.data] }));
    } catch (err) {
      console.error("Помилка додавання:", err);
    }
  },
  removeNote: async (id) => {
  try {
    await deleteNote(id);
    set((state) => ({
     notes: state.notes.filter((n) => String(n.id) !== String(id))
    }));
  } catch (err) {
    console.error("Помилка видалення:", err);
  }
},
  editNote: async (id, data) => {
    try {
      const res = await updateNote(id, { title: data.title, text: data.text });
      set((state) => ({
        notes: state.notes.map((n) => (n.id === id ? res.data : n)),
      }));
    } catch (err) {
      console.error("Помилка оновлення:", err);
    }
  }
}));

export default useNoteStore;