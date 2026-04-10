package engine;

import java.io.File;
import java.nio.file.Path;

public final class DriverDownloadDirManager {
    private static ThreadLocal<Path> paths = new ThreadLocal<>();

    public static Path get() {
        return paths.get();
    }

    public static Path clearSetGet() {
        paths.remove();
        paths.set(Path.of(System.getProperty("user.dir") + File.separator + "target" + File.separator));
        return get();
    }
}
