package com.codegym.saveemail.model;

import org.springframework.web.multipart.MultipartFile;

public class SettingForm {
    private int id;
    private String languages;
    private int pageSize;
    private boolean spamFilter;
    private MultipartFile file;

    public SettingForm() {
    }

    public SettingForm(int id, String languages, int pageSize, boolean spamFilter, MultipartFile file) {
        this.id = id;
        this.languages = languages;
        this.pageSize = pageSize;
        this.spamFilter = spamFilter;
        this.file = file;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLanguages() {
        return languages;
    }

    public void setLanguages(String languages) {
        this.languages = languages;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public boolean isSpamFilter() {
        return spamFilter;
    }

    public void setSpamFilter(boolean spamFilter) {
        this.spamFilter = spamFilter;
    }

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
}
