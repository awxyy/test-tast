package com.dotdot.notes.note.service;

import com.dotdot.notes.note.dto.NoteRequestDto;
import com.dotdot.notes.note.dto.NoteResponseDto;
import com.dotdot.notes.note.entity.Note;
import com.dotdot.notes.note.repo.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    private final ModelMapper modelMapper;

    @Override
    public NoteResponseDto createNote(NoteRequestDto noteRequest) {
        Note note = new Note();
        note.setCreatedAt(LocalDateTime.now());
        note.setText(noteRequest.getText());
        note.setTitle(noteRequest.getTitle());
        return modelMapper.map(noteRepository.save(note), NoteResponseDto.class);
    }

    @Override
    public NoteResponseDto updateNote(NoteRequestDto noteRequest, Long id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found with id: " + id));
        note.setText(noteRequest.getText());
        note.setTitle(noteRequest.getTitle());
        noteRepository.save(note);
        return modelMapper.map(noteRepository.save(note), NoteResponseDto.class);
    }

    @Override
    public void deleteNote(Long id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found with id: " + id));
        noteRepository.delete(note);
    }

    @Override
    public NoteResponseDto getNoteById(Long id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found with id: " + id));
        return modelMapper.map(note, NoteResponseDto.class);
    }

    @Override
     public List<NoteResponseDto> getAllNotes(){
        List<Note> notes = noteRepository.findAll();
        return notes.stream()
                .map(note -> modelMapper.map(note, NoteResponseDto.class))
                .collect(Collectors.toList());
    }
}
