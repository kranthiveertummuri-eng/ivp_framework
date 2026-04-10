package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface IPrintOverlay {

    IPrintOverlay cancel();

    IIntakeItemRecordPage save();

    IPrintOverlay verifyPopupOpen(boolean isDisplayed);

    IPrintOverlay verifySubHeaderDisplayed();

    IPrintOverlay isPIICheckboxSelected(boolean isSelected);

    IPrintOverlay isPIICheckboxEnabled(boolean isSelected);

    IPrintOverlay selectPIICheckbox();

    IPrintOverlay generate();
}
