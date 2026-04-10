package domain.web.page_objects_unified.pages;

import java.util.List;

public interface IInitialFollowUpFullViewEdit {

    IInitialFollowUpFullViewEdit verifyLRD(String expectedLRD);

    IInitialFollowUpFullViewEdit verifyMRD(String expectedMRD);

    IInitialFollowUpFullViewEdit verifyCRD(String expectedCRD);

    IInitialFollowUpFullViewEdit setLRD(String lrdToSet);

    IInitialFollowUpFullViewEdit setMRD(String mrdToSet);

    IInitialFollowUpFullViewEdit verifyInitialPartnerReceiptDate(String label);

    IInitialFollowUpFullViewEdit verifyLatestPartnerReceiptDate(String label);

    IInitialFollowUpFullViewEdit selectVersionTypePickList(String label);

    IInitialFollowUpFullViewEdit verifyAmendmentPickListValues(List<String> expected);

    IInitialFollowUpFullViewEdit setInitialPartnerReceiptDate(String value);

    IInitialFollowUpFullViewEdit setLatestPartnerReceiptDate(String value);

    IInitialFollowUpFullViewEdit setCRD(String crdToSet);

    IInitialFollowUpFullViewEdit clickOnSaveButtonToVerifyDVC();

    IInitialFollowUpFullViewEdit verifyFutureDateFieldErrorMessage(String field, String errorMessage);

    void clickCancel();

    void clickSave();
}
