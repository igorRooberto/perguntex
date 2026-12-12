package com.igor.perguntex.domain.dto;

public record UploadPdfRequestDTO(

        String originalNameFile,
        Long fileSize,
        byte[] content
) {
}
