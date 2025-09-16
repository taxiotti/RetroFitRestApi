package com.example.retrofitrestapi.model;

public class Photo {
    private String id;
    private String author;
    private Long width;
    private Long height;
    private String url;
    private String download_url;

    public String getID() { return id; }
    public void setID(String value) { this.id = value; }

    public String getAuthor() { return author; }
    public void setAuthor(String value) { this.author = value; }

    public Long getWidth() { return width; }
    public void setWidth(Long value) { this.width = value; }

    public Long getHeight() { return height; }
    public void setHeight(Long value) { this.height = value; }

    public String getURL() { return url; }
    public void setURL(String value) { this.url = value; }

    public String getDownload_url() { return download_url; }
    public void setDownload_url(String value) { this.download_url = value; }
}
