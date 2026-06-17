package ua.khpi.oop.lab07.contracts;

public interface Commentable {
    String addComment(String author, String message);

    int commentCount();
}
