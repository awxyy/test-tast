import i18n from 'i18next';
import { initReactI18next } from 'react-i18next';

const resources = {
  en: {
    translation: {
      title: "Notes Manager",
      t_placeholder: "Title",
      c_placeholder: "Note text...",
      add: "Add",
      save: "Update",
      edit: "Edit",
      del: "Delete"
    }
  },
  uk: {
    translation: {
      title: "Менеджер нотаток",
      t_placeholder: "Заголовок",
      c_placeholder: "Текст нотатки...",
      add: "Додати",
      save: "Зберегти",
      edit: "Ред.",
      del: "Видалити"
    }
  }
};

i18n.use(initReactI18next).init({
  resources,
  lng: "uk",
  interpolation: { escapeValue: false }
});

export default i18n;