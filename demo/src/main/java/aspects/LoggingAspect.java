package aspects;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

import java.util.logging.Logger;
//import java.util.Arrays;
@Component
@Aspect
@Order(2)
public class LoggingAspect {
    private Logger logger = Logger.getLogger(LoggingAspect.class.getName());
    // other advice annotations are:
    // @Before, @After, @AfterReturning and @AfterThrowing
    // of which only 
    // @AfterReturning(value = <AspectJ lang expr>, 
    // returing = <identifier of aspect parameter>) worked.
    @Around("@annotation(customAnnotations.ToLog)")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
        //logger.info(" Logger returning: " + returnedValue);
        String methodName = joinPoint.getSignature().getName();
        logger.info(" Logging Aspect: calling pointcut " + methodName);
        //logger.info(" Method(" + methodName + ") will execute");
        //Object[] args = joinPoint.getArgs();
        //logger.info(" Method has arguments: " + Arrays.asList(args));
        //model.Comment newComment = new model.Comment("Aspect", "This comment was added by the LoggingAspect");
        //Object[] newArgs = {newComment};
        //logger.info(" Method will execute with new arguments: " + Arrays.asList(newArgs));
        Object result = joinPoint.proceed();
        logger.info(" Method(" + methodName + ") returned: " + result);
        return result;
    }
}

