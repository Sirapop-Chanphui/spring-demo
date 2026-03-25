package com.techup.spring_demo.service;

import com.techup.spring_demo.dto.NoteRequest;
import com.techup.spring_demo.dto.NoteResponse;
import com.techup.spring_demo.entity.Note;
import com.techup.spring_demo.repository.NoteRepository; //ใช้คุยกับdatabase
import lombok.RequiredArgsConstructor; //ใช้สร้าง constructor อัตโนมัติ
import org.springframework.stereotype.Service; // บอก spring  ว่าเป็น service  นะอันนี้
import java.util.List; // ใช้เก็บ list ของ note

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor

public class NoteService {

    private final NoteRepository noteRepository;

    // ดึง note ทั้งหมด
    public List<NoteResponse> getAll() {
        return noteRepository.findAll().stream().map(this::toResponse).toList();
    }

    // สร้าง note req DTO -> Entity ->save-> res DTO
    public NoteResponse create(NoteRequest req) {
        Note note = new Note();
        note.setTitle(req.getTitle());
        note.setContent(req.getContent());

        Note saved = noteRepository.save(note);
        return toResponse(saved);
    }

    public NoteResponse getById(Long id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));
        return toResponse(note);
    }

    public NoteResponse update(Long id, NoteRequest req) {
        Note existing = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));

        existing.setTitle(req.getTitle());
        existing.setContent(req.getContent());

        Note saved = noteRepository.save(existing);
        return toResponse(saved);
    }

    public void delete(Long id) {
        noteRepository.deleteById(id);
    }

    // ใช้ mapper ใน service
    private NoteResponse toResponse(Note n) {
        return NoteResponse.builder()
                .id(n.getId())
                .title(n.getTitle())
                .content(n.getContent())
                .imageUrl(n.getImageUrl())
                .build();
    }

    /** แนบรูปเข้ากับโน้ต: อัปเดต imageUrl แล้วคืน DTO */
    public NoteResponse attachFileUrl(Long id, String url) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Notenot found"));

        note.setImageUrl(url);
        Note saved = noteRepository.save(note);
        return toResponse(saved);
    }

}
