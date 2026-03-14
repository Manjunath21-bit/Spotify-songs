package com.example.springapp.dto;

public class UploadResponse {
    private String filename;
    private String url;
    private String message;
    private String error;

    public UploadResponse() {}

    public UploadResponse(String filename, String url, String message) {
        this.filename = filename;
        this.url = url;
        this.message = message;
    }

    public UploadResponse(String error) {
        this.error = error;
    }

    // Getters and Setters
    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
