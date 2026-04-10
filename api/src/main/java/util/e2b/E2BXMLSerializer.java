package util.e2b;

import org.simpleframework.xml.Serializer;
import org.simpleframework.xml.convert.AnnotationStrategy;
import org.simpleframework.xml.core.Persister;
import org.simpleframework.xml.strategy.Strategy;
import repository.e2b.E2BR3;

import java.io.File;

public class E2BXMLSerializer {

    public static File serializeE2BR3(E2BR3 e2BR3) {
        Strategy strategy = new AnnotationStrategy();
        Serializer serializer = new Persister(strategy);

        File file = new File("target/R3Serialized.xml");
        try {
            serializer.write(e2BR3, file);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return file;
    }
}
