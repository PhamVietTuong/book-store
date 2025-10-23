package model;

public class Book {
    private int id;
    private String title;
    private String author;
    private double price;
    private int categoryId;
    private String thumbnail;
    private String description;

    public Book() {
    }

    public Book(String title, String author, double price, int categoryId, String thumbnail, String description) {
        this.author = author;
        this.price = price;
        this.title = title;
        this.categoryId = categoryId;
        this.thumbnail = thumbnail;
        this.description = description;
    }

    public Book(int id, String title, String author, double price, int categoryId, String thumbnail, String description) {
        this.id = id;
        this.author = author;
        this.price = price;
        this.title = title;
        this.categoryId = categoryId;
        this.thumbnail = thumbnail;
        this.description = description;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }
}
