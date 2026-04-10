package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

public interface IBulkPrintOverlay {

    IBulkPrintOverlay verifyPopupOpen(boolean isDisplayed);

    IBulkPrintOverlay verifySubHeaderDisplayed();

    IBulkPrintOverlay isPIICheckboxSelected(boolean isSelected);

    IBulkPrintOverlay isPIICheckboxEnabled(boolean isPICheckBoxEnabled);

    IBulkPrintOverlay cancel();

    IInboxItemsPage generate();

    IBulkPrintOverlay clickPCCheckbox();
}