package com.library.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class BorrowRequest {
    private Long bookId;
    private Long childId;
    private String signature;
    private LocalDate dateRetourPrevue;
}