package model.DTO;

public class BookRowViewModel {
    private int id;
    private String title;
    private String author;
    private double price;
    private int categoryId;
    private String categoryName;

    public BookRowViewModel(int id, String author, double price, String title, int categoryId, String categoryName) {
        this.author = author;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.id = id;
        this.price = price;
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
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
}
