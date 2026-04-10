package domain.web.pageobjects.overlays.caseprocessing;

import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface ICasePrintOverlay {

    IIntakeItemRecordPage cancel();

    IIntakeItemRecordPage save();

    ICasePrintOverlay verifyPopupOpen(boolean isDisplayed);

    ICasePrintOverlay verifySubHeaderDisplayed();

    ICasePrintOverlay isPIICheckboxSelected(boolean isSelected);

    ICasePrintOverlay isPIICheckboxEnabled(boolean isSelected);

    ICasePrintOverlay selectPIICheckbox();

    ICasePrintOverlay generate();

    ICasePrintOverlay isUnblindedCheckboxSelected(boolean isSelected);

    ICasePrintOverlay isUnblindedCheckboxEnabled(boolean isSelected);

    public ICasePrintOverlay selectUnblindedCheckbox();

    ICasePrintOverlay verifyPIITooltip();

    ICasePrintOverlay verifyUnblindedTooltip();

    ICasePrintOverlay isUnblindingCheckboxDisplayed(boolean isDisplayed);
}
