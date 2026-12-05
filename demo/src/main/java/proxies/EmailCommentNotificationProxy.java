package proxies;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import model.Comment;
@Component
@Qualifier("email")
public class EmailCommentNotificationProxy implements CommentNotificationProxy {
    @Override
    public void sendComment(Comment comment) {
        // send email
        System.out.println("Sending email notification for comment: " + comment.getText());
    }
}
