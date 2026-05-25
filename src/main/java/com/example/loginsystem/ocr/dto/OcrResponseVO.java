package com.example.loginsystem.ocr.dto;

public class OcrResponseVO {

    private String fileName;
    private String imageDataUri;
    private String recognizedText;
    private long fileSizeBytes;
    private String fileSizeDisplay;
    private int textLineCount;

    public static OcrResponseVO from(OcrResult result) {
        OcrResponseVO vo = new OcrResponseVO();
        vo.setFileName(result.getFileName());
        vo.setImageDataUri(result.getImageDataUri());
        vo.setRecognizedText(result.getRecognizedText());
        vo.setFileSizeBytes(result.getFileSizeBytes());
        vo.setFileSizeDisplay(result.getFileSizeDisplay());
        vo.setTextLineCount(result.getTextLineCount());
        return vo;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getImageDataUri() {
        return imageDataUri;
    }

    public void setImageDataUri(String imageDataUri) {
        this.imageDataUri = imageDataUri;
    }

    public String getRecognizedText() {
        return recognizedText;
    }

    public void setRecognizedText(String recognizedText) {
        this.recognizedText = recognizedText;
    }

    public long getFileSizeBytes() {
        return fileSizeBytes;
    }

    public void setFileSizeBytes(long fileSizeBytes) {
        this.fileSizeBytes = fileSizeBytes;
    }

    public String getFileSizeDisplay() {
        return fileSizeDisplay;
    }

    public void setFileSizeDisplay(String fileSizeDisplay) {
        this.fileSizeDisplay = fileSizeDisplay;
    }

    public int getTextLineCount() {
        return textLineCount;
    }

    public void setTextLineCount(int textLineCount) {
        this.textLineCount = textLineCount;
    }
}
