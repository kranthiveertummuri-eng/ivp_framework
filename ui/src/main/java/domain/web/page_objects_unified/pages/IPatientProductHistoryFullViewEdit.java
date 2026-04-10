package domain.web.page_objects_unified.pages;

import domain.web.page_objects_unified.overlays.ICPJDrugBrowserOverlay;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;

public interface IPatientProductHistoryFullViewEdit {
    IPatientProductHistoryFullViewEdit setNamePartScientificName(String value);

    IPatientProductHistoryFullViewEdit setNamePartTrademarkName(String value);

    IPatientProductHistoryFullViewEdit setNamePartStrengthName(String value);

    IPatientProductHistoryFullViewEdit setNamePartFormName(String value);

    IPatientProductHistoryFullViewEdit setNamePartContainerName(String value);

    IPatientProductHistoryFullViewEdit setNamePartDeviceName(String value);

    IPatientProductHistoryFullViewEdit setNamePartIntentedUseName(String value);

    IPatientProductHistoryFullViewEdit setNamePartInventedName(String value);

    IPatientProductHistoryFullViewEdit setVersionDateNumber(String value);

    IPatientProductHistoryFullViewEdit setStartDate(String date);

    IPatientProductHistoryFullViewEdit setEndDate(String date);

    IPatientProductHistoryFullViewEdit verifyToolTip(String label, String toolTip);

    IPatientProductHistoryFullView clickOnSaveButton();

    IPatientProductHistoryFullViewEdit setProductNameAsReported(String productNameAsReported);

    ICPJDrugBrowserOverlay clickJDrugBrowserIcon();

    IProductSectionOverlay setValueAndPressEnterProductHistory(String productNameAsReported);

    IPatientProductHistoryFullViewEdit setIndicationAsReportedAndPressEnter(String indicationAsReported);

    IPatientProductHistoryFullViewEdit setReactionAsReportedAndPressEnter(String reactionAsReported);

    IPatientProductHistoryFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose();

    IPatientFullView clickSave();
}
