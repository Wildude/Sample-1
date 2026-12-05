package aspects;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.*;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
//import org.aspectj.lang.ProceedingJoinPoint;
import java.util.logging.Logger;

@Component 
@Aspect
@Order(1)
public class SecurityAspect {
    private Logger logger = Logger.getLogger(SecurityAspect.class.getName());
    @Around("@annotation(customAnnotations.ToLog)")
    public Object secure(ProceedingJoinPoint joinPoint) throws Throwable {
        logger.info("Security Aspect: calling pointcut " + joinPoint.getSignature().getName());
        Object result = joinPoint.proceed();
        logger.info(" Security Aspect: Method executed and returned " + result);
        return result;
    }
}
