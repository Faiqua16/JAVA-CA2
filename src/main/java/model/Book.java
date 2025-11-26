package model;

public class Book {
	private int id;
    private String title, author, category, status;
    public Book() { }
    public Book(String title, String author, String category, String status) {
        this.title = title; this.author = author; this.category = category; this.status = status;
    }
    public Book(int id, String title, String author, String category, String status) {
        this(title, author, category, status); this.id = id;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
