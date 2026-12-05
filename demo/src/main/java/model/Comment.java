package model;

public class Comment {
    private String author;
    private String text;
    // constructors
    public Comment(){};
    public Comment(String author, String text){
        this.author = author;
        this.text = text;
    }
    // getters and setters
    public String getAuthor() {
        return author;
    }
    public String getText() {
        return text;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setText(String text) {
        this.text = text;
    }
    @Override
    public String toString() {
        return "Comment{" +
                "author='" + author + '\'' +
                ", text='" + text + '\'' +
                '}';
    }
}
