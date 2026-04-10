package utils.Screenshots;

import java.awt.image.BufferedImage;
import java.io.Serializable;
import java.util.Set;

public interface ShootingStrategy extends Serializable {

    BufferedImage getScreenshot();

    BufferedImage getScreenshot(Set<Coords> coords);

    Set<Coords> prepareCoords(Set<Coords> coordsSet);
}
