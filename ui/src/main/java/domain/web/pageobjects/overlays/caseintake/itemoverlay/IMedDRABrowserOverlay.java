package domain.web.pageobjects.overlays.caseintake.itemoverlay;

public interface IMedDRABrowserOverlay {

    IMedDRABrowserOverlay verifyEncodeSuccess();

    IMedDRABrowserOverlay closeBrowser();

    IMedDRABrowserOverlay populateSearchTerm(String searchTermValue);

    IMedDRABrowserOverlay clickSearchButton();

    IMedDRABrowserOverlay selectRecordByID(int i);

    String getRecordByID(int i);

    IMedDRABrowserOverlay clickConfirmButton();

}
