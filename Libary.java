package practiceStatic;

public class Libary {
    private String bookTitle;
    protected String author;
    int year;
    public String category;

    // getters
    String getBookTitle() {
        return this.bookTitle;
    }

    String getAuthor() {
        return this.author;
    }

    int getYear() {
        return this.year;
    }

    String getCategory() {
        return this.category;
    }

    public void setBookTitle(String newBookTitle) {
        this.bookTitle = newBookTitle;
    }

    public void setAuthor(String newAuthor) {
        this.author = newAuthor;
    }

    public void setYear(int newYear) {
        this.year = newYear;
    }

    public void setCategory(String newCategory) {
        this.category = newCategory;
    }
}
