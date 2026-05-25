package com.example.loginsystem.ocr.dto;

public class OcrResult {

    private final String fileName;
    private final String imageDataUri;
    private final String recognizedText;
    private final long fileSizeBytes;

    public OcrResult(String fileName, String imageDataUri, String recognizedText, long fileSizeBytes) {
        this.fileName = fileName;
        this.imageDataUri = imageDataUri;
        this.recognizedText = recognizedText;
        this.fileSizeBytes = fileSizeBytes;
    }

    public String getFileName() {
        return fileName;
    }

    public String getImageDataUri() {
        return imageDataUri;
    }

    public String getRecognizedText() {
        return recognizedText;
    }

    public long getFileSizeBytes() {
        return fileSizeBytes;
    }

    public String getFileSizeDisplay() {
        if (fileSizeBytes < 1024) {
            return fileSizeBytes + " B";
        }
        if (fileSizeBytes < 1024 * 1024) {
            return String.format("%.1f KB", fileSizeBytes / 1024.0);
        }
        return String.format("%.1f MB", fileSizeBytes / (1024.0 * 1024.0));
    }

    public int getTextLineCount() {
        if (recognizedText == null || recognizedText.isBlank()) {
            return 0;
        }
        return recognizedText.split("\\R").length;
    }
}
