package com.igor.perguntex.controller;

import com.igor.perguntex.domain.dto.UploadPdfRequestDTO;
import com.igor.perguntex.usecase.PerguntexService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@RestController
@RequestMapping("/api/v1/perguntex")
@RequiredArgsConstructor
public class PerguntexController {

    private final PerguntexService perguntexService;

    @PostMapping("/upload-pdf")
    public ResponseEntity<String> uploadPdf(@RequestParam(name = "file")  MultipartFile multipartFile) throws IOException {

        UploadPdfRequestDTO pdfRequestDTO = new UploadPdfRequestDTO(
                multipartFile.getOriginalFilename(),
                multipartFile.getSize(),
                multipartFile.getBytes()
        );

        return ResponseEntity.ok().body(perguntexService.executeEmbeddingAndSaveDB(pdfRequestDTO));
    }
}
