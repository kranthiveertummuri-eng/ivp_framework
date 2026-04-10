package utils.Screenshots;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class AShot implements Serializable {

    private ShootingStrategy shootingStrategy = new SimpleShootingStrategy();
    private Set<Coords> ignoredAreas = new HashSet<>();

    public AShot shootingStrategy(ShootingStrategy strategy) {
        this.shootingStrategy = strategy;
        return this;
    }

    public Screenshot takeScreenshot() {
        Screenshot screenshot = new Screenshot(shootingStrategy.getScreenshot());
        return screenshot;
    }

    @SuppressWarnings("UnusedDeclaration")
    public synchronized AShot ignoredAreas(final Set<Coords> ignoredAreas) {
        this.ignoredAreas = ignoredAreas;
        return this;
    }

    @SuppressWarnings("UnusedDeclaration")
    public synchronized AShot addIgnoredArea(Coords area) {
        this.ignoredAreas.add(area);
        return this;
    }

}

