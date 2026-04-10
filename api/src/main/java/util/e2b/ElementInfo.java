package util.e2b;


import repository.e2b.ReportSection;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface ElementInfo {
    String elementName() default "";
    String elementNumber() default "";
    ReportSection section() default ReportSection.NONE;
}
