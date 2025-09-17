package com.codegym.saveemail.model;

public class Setting {
    private int id;
    private String languages;
    private int pageSize;
    private boolean spamFilter;
    private String image;

    public Setting() {
    }

    public Setting(int id, String languages, int pageSize, boolean spamFilter, String image) {
        this.id = id;
        this.languages = languages;
        this.pageSize = pageSize;
        this.spamFilter = spamFilter;
        this.image = image;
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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }


    @Override
    public String toString() {
        return "Setting{" +
                "id=" + id +
                ", languages='" + languages + '\'' +
                ", pageSize=" + pageSize +
                ", spamFilter=" + spamFilter +
                ", image='" + image + '\'' +
                '}';
    }
}
