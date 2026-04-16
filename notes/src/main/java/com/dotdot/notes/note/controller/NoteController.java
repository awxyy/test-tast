package com.dotdot.notes.note.controller;

import com.dotdot.notes.note.dto.NoteRequestDto;
import com.dotdot.notes.note.dto.NoteResponseDto;
import com.dotdot.notes.note.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notes")
@CrossOrigin(origins = "http://localhost:5173")
public class NoteController {
    private final NoteService noteService;

    @PostMapping
    public ResponseEntity<NoteResponseDto> addNote(@RequestBody @Valid NoteRequestDto noteRequestDto) {
        NoteResponseDto noteResponseDto = noteService.createNote(noteRequestDto);
        return ResponseEntity.ok(noteResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<NoteResponseDto> deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteResponseDto> updateNote(@RequestBody @Valid NoteRequestDto noteRequestDto, @PathVariable Long id) {
        NoteResponseDto noteResponseDto = noteService.updateNote(noteRequestDto, id);
        return  ResponseEntity.ok(noteResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<NoteResponseDto>> getAllNotes() {
        List<NoteResponseDto> noteResponseDtos = noteService.getAllNotes();
        return ResponseEntity.ok(noteResponseDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NoteResponseDto> getNoteById(@PathVariable Long id) {
        NoteResponseDto noteResponseDto = noteService.getNoteById(id);
        return ResponseEntity.ok(noteResponseDto);
    }

}
