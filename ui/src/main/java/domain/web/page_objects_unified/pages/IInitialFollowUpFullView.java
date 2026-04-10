package domain.web.page_objects_unified.pages;

public interface IInitialFollowUpFullView {

    IInitialFollowUpFullViewEdit clickEditButton();

    IInitialFollowUpFullView verifyLRD(String expectedLRD);

    IInitialFollowUpFullView verifyMRD(String expectedMRD);

    IInitialFollowUpFullView verifyCRD(String expectedCRD);

    IInitialFollowUpFullView verifyInitialPartnerReceiptDateValue(String expectedDate);

    IInitialFollowUpFullView verifyLatestPartnerReceiptDateValue(String expectedDate);

    IInitialFollowUpFullView verifyInitialPartnerReceiptDate(String label);

    IInitialFollowUpFullView verifyLatestPartnerReceiptDate(String label);

    IInitialFollowUpFullView verifyLatestPartnerReceiptBackEndDate(String date);

    IInitialFollowUpFullView verifyInitialPartnerReceiptBackEndDate(String date);

    IEventFullView verifyVersionTypeText(String VerTypText);

    IEventFullView verifyReasonAmendmentNullificationText(String ReasomAmendmentText);

    IEventFullView verifyOtherReasonAmendmentNullificationText(String otherReasomAmendmentText);

    IEventFullView verifyValuebyFieldName(String fieldName, String VerTypText);

    IEventFullView verifyValueFormatbyFieldName(String fieldName, String format);
}
