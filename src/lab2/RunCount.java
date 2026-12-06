package lab2;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Аннотация: сколько раз вызвать метод
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface RunCount {

    int value();
}
