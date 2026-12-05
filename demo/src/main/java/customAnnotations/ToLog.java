package customAnnotations;

import java.lang.annotation.*;
// defining a custom annotation ToLog
// in java annotations aren't intercepted at runtime (default)
@Retention(RetentionPolicy.RUNTIME) 
// the target is a language element which can be anything (class, method, field, etc.)
@Target(ElementType.METHOD) 
public @interface ToLog {}