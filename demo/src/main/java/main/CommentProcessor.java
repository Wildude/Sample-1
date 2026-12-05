package main;
import org.springframework.context.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.beans.factory.config.BeanDefinition;

import model.Comment;
@Component
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
public class CommentProcessor {
    private Comment comment;
    //
    public void setComment(Comment comment) {
        this.comment = comment;
    }
    public void processComment() {
        // changes comment content
        System.out.println("Processing comment: " + comment.getText());
    }
    public void validateComment() {
        // validates comment content (changes it)
        System.out.println("Validating comment: " + comment.getText());
    }
    public Comment getComment() {
        return comment;
    }
}
