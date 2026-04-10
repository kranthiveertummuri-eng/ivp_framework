package domain.web.page_objects_unified.pages;

import domain.web.pageobjects.components.RelatedList;
import utils.LocalizationUtils;

public interface IPatientProductHistoryFullView {
    ISubstanceInformationEditPage clickNewSubstanceInformation();

    ISubstanceInformationFullViewPage clickOnSubstanceInformationInGrid(String initials);

    IPatientProductHistoryFullView verifyProductNameAsReported(String expectedProductNameAsReported);

    IPatientProductHistoryFullView verifyProductName(String expectedProductName);

    IPatientProductHistoryFullView verifyStartDate(String date);

    IPatientProductHistoryFullViewEdit clickOnEditButtonFullView();

    IPatientProductHistoryFullView verifyEndDate(String date);

    IPatientProductHistoryFullView verifyTextInFullView(String label, String value);


    IPatientProductHistoryFullView verifyGenericName(String expectedGenericName);

    IPatientProductHistoryFullView verifyIndicationAsReported(String indicationAsReported);

    IPatientProductHistoryFullView verifyReactionAsReported(String reactionAsReported);

    IPatientProductHistoryFullView verifyMpId(String mpid);

    IPatientProductHistoryFullView verifyMpidVersionDateNumber(String mpidVersionDateNumber);

    ISubstanceInformationEditPage clickSubstanceEditIcon(String name);

    IPatientProductHistoryFullView verifyMpidVersionDateNumberFieldValue(String value);
}
