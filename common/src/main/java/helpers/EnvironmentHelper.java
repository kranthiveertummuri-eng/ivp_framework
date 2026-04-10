package helpers;

import lombok.experimental.UtilityClass;
import org.aeonbits.owner.ConfigFactory;

@UtilityClass
public class EnvironmentHelper {
    public static final Environment ENV = ConfigFactory.create(Environment.class);
}
