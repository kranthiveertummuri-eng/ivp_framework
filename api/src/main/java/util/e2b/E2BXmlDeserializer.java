package util.e2b;

import org.simpleframework.xml.Serializer;
import org.simpleframework.xml.convert.AnnotationStrategy;
import org.simpleframework.xml.core.Persister;
import org.simpleframework.xml.strategy.Strategy;
import repository.e2b.E2BR3;
import repository.e2b.Ichicsr;

import java.io.File;

public class E2BXmlDeserializer {

   public static Ichicsr deserializeR2Xml(File e2bR2XMLFile) {
       Strategy strategy = new AnnotationStrategy();
       Serializer serializer = new Persister(strategy);
       try {
           return serializer.read(Ichicsr.class, e2bR2XMLFile);
       } catch (Exception e) {
           throw new RuntimeException("Parsing error of XML file. " + e.getMessage());
       }
   }

    public static E2BR3 deserializeR3Xml(File e2bR2XMLFile) {
        Strategy strategy = new AnnotationStrategy();
        Serializer serializer = new Persister(strategy);
        try {
            return serializer.read(E2BR3.class, e2bR2XMLFile);
        } catch (Exception e) {
            throw new RuntimeException("Parsing error of XML file. " + e.getMessage());
        }
    }

}
