package com.techup.spring_demo.controller;

import com.techup.spring_demo.dto.NoteRequest;
import com.techup.spring_demo.dto.NoteResponse;
import com.techup.spring_demo.service.NoteService; //ใช้คุยกับdatabase
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor; //ใช้สร้าง constructor อัตโนมัติ
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // ใช้สำหรับ REST API
import java.util.List; // ใช้เก็บ list ของ note
import java.net.URI;

import com.techup.spring_demo.service.SupabaseStorageService;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {
    private final NoteService noteService;
    private final SupabaseStorageService supabaseStorageService; // ✅ ฉีด service อัปโหลดเข้ามา

    @GetMapping
    public ResponseEntity<List<NoteResponse>> getNotes() {
        List<NoteResponse> data = noteService.getAll();
        return ResponseEntity.ok(data);
    }

    @PostMapping
    public ResponseEntity<NoteResponse> create(@Valid @RequestBody NoteRequest req) {
        NoteResponse created = noteService.create(req);

        URI location = URI.create("/api/notes/" + created.getId());
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NoteResponse> getById(@PathVariable Long id) {
        NoteResponse data = noteService.getById(id);
        return ResponseEntity.ok(data);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody NoteRequest req) {
        NoteResponse updated = noteService.update(id, req);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        noteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * อัปโหลดไฟล์ แล้วผูกURL เข้ากับโน้ต
     */

    @PostMapping("/{id}/upload")
    public ResponseEntity<NoteResponse> uploadForNote(@PathVariable Long id,
            @RequestParam("file") MultipartFile file) {
        String url = supabaseStorageService.uploadFile(file);
        NoteResponse updated = noteService.attachFileUrl(id, url);
        return ResponseEntity.ok(updated);
    }
}
