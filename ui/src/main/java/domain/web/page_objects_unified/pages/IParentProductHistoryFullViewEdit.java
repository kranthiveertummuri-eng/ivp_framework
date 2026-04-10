package domain.web.page_objects_unified.pages;

import domain.web.page_objects_unified.overlays.ICPJDrugBrowserOverlay;

public interface IParentProductHistoryFullViewEdit {

    IParentProductHistoryFullViewEdit setProductNameAsReported(String productNameAsReported);

    ICPJDrugBrowserOverlay clickJDrugBrowserIcon();

    IParentProductHistoryFullViewEdit setValueAndPressEnterProductNameAsReported(String productNameAsReported);

    IParentProductHistoryFullViewEdit verifyProductEncodedSuccessfullyMessage();

    IParentFullView clickOnSaveProductHistory();

    IParentProductHistoryFullViewEdit setIndicationAsReportedAndPressEnter(String indicationAsReported);

    IParentProductHistoryFullViewEdit setReactionAsReportedAndPressEnter(String reactionAsReported);

    IParentProductHistoryFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose();

    IParentProductHistoryFullViewEdit verifyIndicationAsReported(String indicationAsReported);

    IParentProductHistoryFullViewEdit verifyReactionAsReported(String reactionAsReported);

    IParentProductHistoryFullViewEdit verifyIndicationMedDraLLT(String indicationMedDraLLT);

    IParentProductHistoryFullViewEdit verifyIndicationMedDraPT(String indicationMedDraPT);

    IParentProductHistoryFullViewEdit verifyReactionMedDraLLT(String reactionMedDraLLT);

    IParentProductHistoryFullViewEdit verifyReactionMedDraPT(String reactionMedDraPT);
    IParentProductHistoryFullViewEdit verifyNamePartInventedNameFieldIsPresent();
    IParentProductHistoryFullViewEdit verifyNamePartScientificNameFieldIsPresent();
    IParentProductHistoryFullViewEdit verifyNamePartContainerNameFieldIsPresent();
    IParentProductHistoryFullViewEdit verifyNamePartFormNameFieldIsPresent();
    IParentProductHistoryFullViewEdit verifyNamePartTrademarkNameFieldIsPresent();
    IParentProductHistoryFullViewEdit verifyNamePartDeviceNameFieldIsPresent();
    IParentProductHistoryFullViewEdit verifyNamePartStrengthNameFieldIsPresent();
    IParentProductHistoryFullViewEdit verifyNamePartIntendedUseNameFieldIsPresent();
    IParentProductHistoryFullViewEdit verifyMpidVersionDateNumberFieldIsPresent();
    IParentProductHistoryFullViewEdit verifyMpidVersionDateNumberFieldLength(int length);
    IParentProductHistoryFullViewEdit setNamePartInventedNameFieldValue(String value);
    IParentProductHistoryFullViewEdit setNamePartScientificNameFieldValue(String value);
    IParentProductHistoryFullViewEdit setNamePartContainerNameFieldValue(String value);
    IParentProductHistoryFullViewEdit setNamePartFormNameFieldValue(String value);
    IParentProductHistoryFullViewEdit setNamePartTrademarkNameFieldValue(String value);
    IParentProductHistoryFullViewEdit setNamePartDeviceNameFieldValue(String value);
    IParentProductHistoryFullViewEdit setNamePartStrengthNameFieldValue(String value);
    IParentProductHistoryFullViewEdit setNamePartIntendedUseNameFieldValue(String value);
    IParentProductHistoryFullViewEdit setMpidVersionDateNumberFieldValue(String value);
}
