package util.e2b.sample;

import org.simpleframework.xml.Serializer;
import org.simpleframework.xml.convert.AnnotationStrategy;
import org.simpleframework.xml.core.Persister;

import java.io.File;

public class Main {
    public static void main(String[] args) throws Exception {
        Serializer ser = new Persister(new AnnotationStrategy()); // Don't miss the AnnotationStrategy!

        File f = new File("api/src/main/java/util/e2b/sample/question.xml");
        f.createNewFile();
        Question q = ser.read(Question.class, f);
        System.out.println(q);
    }
}
