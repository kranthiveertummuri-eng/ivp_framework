package domain.web.page_objects_unified.pages;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;

public interface IProductIndicatorFullViewEdit {

    IProductIndicatorFullViewEdit verifyPopupOpen();

    IProductIndicatorFullViewEdit fillProductIndicator(String value);

    IMedDRABrowserOverlay openMedDRABrowser();

    IProductIndicatorFullViewEdit save();

    IProductIndicatorFullViewEdit verifyIndicationMedDRALLT(String encodedValue);

    IProductIndicatorFullViewEdit cancel();
}
