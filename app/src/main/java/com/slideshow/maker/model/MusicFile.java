package com.slideshow.maker.model;

public class MusicFile {
    private String fileName;
    private String filePath;

    public MusicFile(String fileName, String filePath) {
        this.fileName = fileName;
        this.filePath = filePath;
    }

    public String getFileName() {
        return fileName;
    }

    public String getFilePath() {
        return filePath;
    }
}
