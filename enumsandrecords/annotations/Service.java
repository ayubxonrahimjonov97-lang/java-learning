package enumsandrecords.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// @Retention(RUNTIME): keep the label while the program runs,
// so code can check for it with isAnnotationPresent(...).
// Without it, the label is gone after compiling and the check returns false.
@Retention(RetentionPolicy.RUNTIME)
// @Target(TYPE): this label can only be put on classes (and interfaces/enums/records)
@Target(ElementType.TYPE)
// @interface (with @) declares a NEW annotation named Service
public @interface Service {
}
