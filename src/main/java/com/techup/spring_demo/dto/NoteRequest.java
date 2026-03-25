package com.techup.spring_demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

//ใช้รับข้อมูลจาก client และใส่ validation

@Data
public class NoteRequest {
    @NotBlank(message = "title require")
    @Size(max = 255, message = "title no more than 255 letter")
    private String title;

    @Size(max = 10_000, message = "content no more than 10,000 letter")
    private String content;
}
