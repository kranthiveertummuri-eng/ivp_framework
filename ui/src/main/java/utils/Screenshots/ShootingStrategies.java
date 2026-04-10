package utils.Screenshots;

import utils.ViewportPastingDecorator;

public final class ShootingStrategies {

    private ShootingStrategies() {
        throw new UnsupportedOperationException();
    }

    public static ShootingStrategy simple() {
        return new SimpleShootingStrategy();
    }

    public static ShootingStrategy viewportPasting(ShootingStrategy shootingStrategy, int scrollTimeout) {
        return new ViewportPastingDecorator(shootingStrategy).withScrollTimeout(scrollTimeout);
    }

    public static ShootingStrategy viewportPasting(int scrollTimeout) {
        return viewportPasting(simple(), scrollTimeout);
    }
}