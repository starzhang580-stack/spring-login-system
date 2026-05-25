package com.example.loginsystem.ocr.service;

import com.example.loginsystem.ocr.dto.OcrResult;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Base64;
import java.util.Locale;
import java.util.Set;

@Service
public class OcrService {

    private static final Set<String> ALLOWED_TYPES = Set.of("image/jpeg", "image/png");
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of(".jpg", ".jpeg", ".png");

    private final Tesseract tesseract;

    public OcrService(Tesseract tesseract) {
        this.tesseract = tesseract;
    }

    public OcrResult recognize(MultipartFile file) throws IOException, TesseractException {
        validateFile(file);

        byte[] bytes = file.getBytes();
        BufferedImage image = ImageIO.read(file.getInputStream());
        if (image == null) {
            throw new IllegalArgumentException("无法读取图片，请确认文件为有效的 JPG/PNG");
        }

        String text = tesseract.doOCR(image);
        if (text == null) {
            text = "";
        }
        text = text.strip();
        if (text.isEmpty()) {
            text = "（未识别到文字，请尝试更清晰的图片或调整 Tesseract 语言包）";
        }

        String mimeType = file.getContentType() != null ? file.getContentType() : "image/png";
        String dataUri = "data:" + mimeType + ";base64," + Base64.getEncoder().encodeToString(bytes);
        String fileName = file.getOriginalFilename() != null ? file.getOriginalFilename() : "image";

        return new OcrResult(fileName, dataUri, text, file.getSize());
    }

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("请上传图片文件");
        }

        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_TYPES.contains(contentType.toLowerCase(Locale.ROOT))) {
            throw new IllegalArgumentException("仅支持 JPG、PNG 格式图片");
        }

        String filename = file.getOriginalFilename();
        if (filename == null) {
            throw new IllegalArgumentException("文件名无效");
        }

        String lowerName = filename.toLowerCase(Locale.ROOT);
        boolean validExt = ALLOWED_EXTENSIONS.stream().anyMatch(lowerName::endsWith);
        if (!validExt) {
            throw new IllegalArgumentException("仅支持 .jpg、.jpeg、.png 扩展名");
        }
    }
}
