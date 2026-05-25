package com.example.loginsystem.api.controller;

import com.example.loginsystem.common.ApiResponse;
import com.example.loginsystem.ocr.dto.OcrResponseVO;
import com.example.loginsystem.ocr.dto.OcrResult;
import com.example.loginsystem.ocr.service.OcrService;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/ocr")
public class OcrApiController {

    private final OcrService ocrService;

    public OcrApiController(OcrService ocrService) {
        this.ocrService = ocrService;
    }

    @PostMapping("/recognize")
    public ApiResponse<OcrResponseVO> recognize(@RequestParam("file") MultipartFile file) throws Exception {
        try {
            OcrResult result = ocrService.recognize(file);
            return ApiResponse.success(OcrResponseVO.from(result));
        } catch (TesseractException ex) {
            throw new IllegalArgumentException("OCR 识别失败，请检查 Tesseract 配置: " + ex.getMessage());
        }
    }
}
