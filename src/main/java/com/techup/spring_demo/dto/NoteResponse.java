package com.techup.spring_demo.dto;

import lombok.Builder;
import lombok.Value;

// เลือกส่งข้อมูลที่เขาขอมา ไม่ส่ง entity ออกไปทั้งหมด

@Value
@Builder
public class NoteResponse {
    Long id;
    String title;
    String content;
    String imageUrl; 
}
 