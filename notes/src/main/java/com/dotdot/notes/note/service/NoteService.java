package com.dotdot.notes.note.service;

import com.dotdot.notes.note.dto.NoteRequestDto;
import com.dotdot.notes.note.dto.NoteResponseDto;

import java.util.List;

public interface NoteService {
    NoteResponseDto createNote(NoteRequestDto noteRequest);
    NoteResponseDto updateNote(NoteRequestDto noteRequest, Long id);
    void deleteNote(Long id);
    NoteResponseDto getNoteById(Long id);
    List<NoteResponseDto> getAllNotes();
}
