package repositories;
import org.springframework.stereotype.*;

import model.Comment;
@Repository
public class DBCommentRepository implements CommentRepository {
    @Override
    public void storeComment(Comment comment) {
        // store in DB
        System.out.println("Storing comment in DB: " + comment.getText());
    }
    @Override
    public void deleteComment(Comment comment) {
        // delete from DB
        System.out.println("Deleting comment from DB: " + comment.getText());
    }
}