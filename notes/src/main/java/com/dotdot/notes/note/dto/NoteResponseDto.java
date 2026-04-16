package com.dotdot.notes.note.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NoteResponseDto {
    private long id;
    private String title;
    private String text;
    private LocalDateTime createdAt;
}
