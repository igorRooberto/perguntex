package com.igor.perguntex.usecase;

import com.igor.perguntex.domain.dto.UploadPdfRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PerguntexService {

    public String executeEmbeddingAndSaveDB(UploadPdfRequestDTO requestDTO){
        return "Uploaded File Successfully - THIS IS A TEST";
    }
}
