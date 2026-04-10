package utils.Screenshots;

import com.codeborne.selenide.WebDriverRunner;
import org.apache.commons.io.IOUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Set;

public class SimpleShootingStrategy implements ShootingStrategy {

    @Override
    public BufferedImage getScreenshot() {
        ByteArrayInputStream imageArrayStream = null;
        try {
            imageArrayStream = new ByteArrayInputStream(((TakesScreenshot) WebDriverRunner.getWebDriver()).getScreenshotAs(OutputType.BYTES));
            return ImageIO.read(imageArrayStream);
        } catch (IOException e) {
            throw new RuntimeException("Can not parse screenshot data", e);
        } finally {
            IOUtils.closeQuietly(imageArrayStream);
        }
    }

    @Override
    public BufferedImage getScreenshot(Set<Coords> coords) {
        return getScreenshot();
    }

    @Override
    public Set<Coords> prepareCoords(Set<Coords> coordsSet) {
        return coordsSet;
    }
}