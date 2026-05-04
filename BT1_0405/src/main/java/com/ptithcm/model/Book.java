package com.ptithcm.model;

public class Book {
    private Long id;
    private String title ;
    private String author;
    private String genre;
    private Integer year;
    private  Integer pages;
    private String publisher;

    public Book(String title, String author, Long id, String genre, Integer year, Integer pages, String publisher) {
        this.title = title;
        this.author = author;
        this.id = id;
        this.genre = genre;
        this.year = year;
        this.pages = pages;
        this.publisher = publisher;
    }
    public Book(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getPages() {
        return pages;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}
