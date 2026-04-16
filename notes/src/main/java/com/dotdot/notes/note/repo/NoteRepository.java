package com.dotdot.notes.note.repo;

import com.dotdot.notes.note.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Note, Long> {
}
