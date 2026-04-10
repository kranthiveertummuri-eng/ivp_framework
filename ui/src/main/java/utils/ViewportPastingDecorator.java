package utils;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.JavascriptExecutor;
import utils.Screenshots.Coords;
import utils.Screenshots.ShootingDecorator;
import utils.Screenshots.ShootingStrategy;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.HashSet;
import java.util.Set;


public class ViewportPastingDecorator extends ShootingDecorator {
    private int scrollTimeout = 100;
    private Coords shootingArea;

    public ViewportPastingDecorator(ShootingStrategy strategy) {
        super(strategy);
    }

    public ViewportPastingDecorator withScrollTimeout(int scrollTimeout) {
        this.scrollTimeout = scrollTimeout;
        return this;
    }


    @Override
    public BufferedImage getScreenshot() {
        return getScreenshot(null);
    }

    public BufferedImage getScreenshot(Set<Coords> coordsSet) {
        JavascriptExecutor js = (JavascriptExecutor) WebDriverRunner.getWebDriver();

        int pageHeight = Integer.parseInt(Selenide.executeJavaScript("return document.documentElement.scrollHeight").toString());
        int pageWidth = Integer.parseInt(Selenide.executeJavaScript("return window.innerWidth").toString());
        int viewportHeight = Integer.parseInt(Selenide.executeJavaScript("return window.innerHeight").toString());
        shootingArea = getShootingCoords(coordsSet, pageWidth, pageHeight, viewportHeight);

        BufferedImage finalImage = new BufferedImage(pageWidth, shootingArea.height, BufferedImage.TYPE_3BYTE_BGR);
        Graphics2D graphics = finalImage.createGraphics();

        int scrollTimes = (int) Math.ceil(shootingArea.getHeight() / viewportHeight);
        for (int n = 0; n < scrollTimes; n++) {
            scrollVertically(shootingArea.y + viewportHeight * n);
            waitForScrolling();
            BufferedImage part = getShootingStrategy().getScreenshot();
            graphics.drawImage(part, 0, getCurrentScrollY(js) - shootingArea.y, null);
        }

        graphics.dispose();
        return finalImage;
    }

    public Set<Coords> prepareCoords(Set<Coords> coordsSet) {
        return shootingArea == null ? coordsSet : shiftCoords(coordsSet, shootingArea);
    }

    protected int getCurrentScrollY(JavascriptExecutor js) {
        return ((Number) js.executeScript("var scrY = window.scrollY;"
                + "if(scrY){return scrY;} else {return 0;}")).intValue();
    }

    protected void scrollVertically(int scrollY) {
        Selenide.executeJavaScript("scrollTo(0, arguments[0]); return [];", scrollY);
    }

    private Coords getShootingCoords(Set<Coords> coords, int pageWidth, int pageHeight, int viewPortHeight) {
        if (coords == null || coords.isEmpty()) {
            return new Coords(0, 0, pageWidth, pageHeight);
        } else {
            return extendShootingArea(Coords.unity(coords), viewPortHeight, pageHeight);
        }
    }

    private Set<Coords> shiftCoords(Set<Coords> coordsSet, Coords shootingArea) {
        Set<Coords> shiftedCoords = new HashSet<>();
        if (coordsSet != null) {
            for (Coords coords : coordsSet) {
                coords.y -= shootingArea.y;
                shiftedCoords.add(coords);
            }
        }
        return shiftedCoords;
    }

    private Coords extendShootingArea(Coords shootingCoords, int viewportHeight, int pageHeight) {
        int halfViewport = viewportHeight / 2;
        shootingCoords.y = Math.max(shootingCoords.y - halfViewport / 2, 0);
        shootingCoords.height = Math.min(shootingCoords.height + halfViewport, pageHeight);
        return shootingCoords;
    }

    private void waitForScrolling() {
        try {
            Thread.sleep(scrollTimeout);
        } catch (InterruptedException e) {
            throw new IllegalStateException("Exception while waiting for scrolling", e);
        }
    }
}
