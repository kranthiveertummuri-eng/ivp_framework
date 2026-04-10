package domain.web.pageobjects.pages.IntakeItem;


import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.IntakeComponentModel;

import java.util.List;

public interface IIntakeItemCreation<T> {

    IIntakeItemCreation selectCaseType(String caseType);
    IIntakeItemCreation closethreeLinesButtonPopUp();
    IIntakeItemCreation verifyErrorMessageForInitialFollowUpSection(String... dvcs);
    IIntakeItemCreation selectCaseCategory(String caseCategory);
    IIntakeItemCreation verifyCaseCategoryValues(List<String> value);

    IIntakeItemCreation selectCountryOfIncidence(String countryOfIncidence);

    IIntakeItemCreation setLocalReceiptDate(String localReceiptDate);

    IIntakeItemCreation enterLocalReceiptDate(String localReceiptDate);

    IIntakeItemCreation enterCentralReceiptDate(String centralReceiptDate);

    IIntakeItemCreation setCentralReceiptDate(String centralReceiptDate);

    IIntakeItemCreation setManufacturerReceiptDate(String ManufacturerReceiptDate);

    String getLocalReceiptDate();

    String getCentralReceiptDate();

    String getManufacturerReceiptDate();

    IIntakeItemScreen saveIntakeItemPage();


    IChangeOwnerOverlay selectOwner(String owner);

    IChangeOwnerOverlay searchOwner(String owner);

    IInboxItemRecordPage save();

    IInboxItemRecordPage clickOnIntakeSubmitButton();

    IInboxItemRecordPage clickOnsave();

    IIntakeItemCreation verifyCasesTab();

    IIntakeItemScreen createBasicIntake();

    IIntakeItemCreation fillFields(IntakeComponentModel intakeModel);
}
