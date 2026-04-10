package domain.web.page_objects_unified.pages;

public interface IParentProductHistoryFullView {

    ISubstanceInformationEditPage clickNewSubstanceInformation();

    IParentProductHistoryFullView verifyStatDate(String race);

    IParentProductHistoryFullView verifyProductName(String prodName);

    IParentProductHistoryFullView verifyGenericName(String genericName);

    IParentProductHistoryFullView verifyProductNameAsReported(String prodNameRepoValue);

    IParentProductHistoryFullView verifyReactionMedDRALLT(String reactionMedDRALLTValue);

    IParentProductHistoryFullView verifyReactionMedDRAPT(String reactionMedDRAPTValue);

    IParentProductHistoryFullView verifyReactionAsReported(String reactionAsReportedValue);

    IParentProductHistoryFullView verifyMpId(String mpid);

    IParentProductHistoryFullView verifyMpidVersionDateNumber(String mpidVersionDateNumber);

    IParentProductHistoryFullViewEdit clickEdit();
    IParentProductHistoryFullView verifyNamePartInventedNameFieldValue(String value);
    IParentProductHistoryFullView verifyNamePartScientificNameFieldValue(String value);
    IParentProductHistoryFullView verifyNamePartContainerNameFieldValue(String value);
    IParentProductHistoryFullView verifyNamePartFormNameFieldValue(String value);
    IParentProductHistoryFullView verifyNamePartTrademarkNameFieldValue(String value);
    IParentProductHistoryFullView verifyNamePartDeviceNameFieldValue(String value);
    IParentProductHistoryFullView verifyNamePartStrengthNameFieldValue(String value);
    IParentProductHistoryFullView verifyNamePartIntendedUseNameFieldValue(String value);
    IParentProductHistoryFullView verifyMpidVersionDateNumberFieldValue(String value);
    IParentProductHistoryFullView verifyFieldTooltip(String fieldName, String tooltip);
}
