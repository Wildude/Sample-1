package services;
import proxies.CommentNotificationProxy;
import repositories.CommentRepository;

import org.springframework.context.ApplicationContext;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Lazy;

import java.util.logging.Logger;    
//import java.lang.annotation.*;

import customAnnotations.ToLog;
import model.Comment;
import main.CommentProcessor;

@Service
@Lazy
public class CommentService {
    /*
    // the correct way to inject prototype-scoped beans into a singleton-scoped bean
    
    */
    //@Autowired                                                                                                                                                                                                                                                                                           
    private ApplicationContext context;
    private Logger logger = Logger.getLogger(CommentService.class.getName());
    // the wrong way to inject prototype-scoped beans into a singleton-scoped bean
    // private CommentProcessor commentProcessor;
    private final CommentRepository commentRepository;
    private final CommentNotificationProxy commentNotificationProxy;
    // @Autowired // (not required due to single constructor)
    public CommentService(
        CommentRepository commentRepository, 
        @Qualifier("push")CommentNotificationProxy commentNotificationProxy) {
        this.commentRepository = commentRepository;
        this.commentNotificationProxy = commentNotificationProxy;
    }

    public String publishComment(Comment comment) {
        logger.info("Publishing comment " + comment.getText());
        // the correct way to inject prototype-scoped beans into a singleton-scoped bean
        CommentProcessor commentProcessor = context.getBean(CommentProcessor.class);
        commentProcessor.setComment(comment);
        commentProcessor.processComment();
        commentProcessor.validateComment();
        //
        commentRepository.storeComment(comment);
        commentNotificationProxy.sendComment(comment);
        return "SUCCESS";
    }
    @ToLog 
    public void deleteComment(Comment comment) {
        logger.info("Deleting comment " + comment.getText());
        commentRepository.deleteComment(comment);
    }
}
