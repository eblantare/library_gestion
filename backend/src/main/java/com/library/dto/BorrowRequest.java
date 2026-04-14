// BorrowRequest.java
package com.library.dto;

import lombok.Data;

@Data
public class BorrowRequest {
    private Long bookId;
    private Long childId;
    private String signature;
}
