package repositories;
import model.Comment;
public interface CommentRepository {
    void storeComment(Comment comment);
    void deleteComment(Comment comment);
}
