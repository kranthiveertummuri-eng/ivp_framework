package domain.web.pageobjects.components.caseintake;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;

public interface ICaseCompareComponent<T> {
    ICaseCompareComponent selectRelationship(String relationship);
    ICaseCompareComponent clickOnSaveButton();
    ICaseCompareComponent selectJustification(String justification);
    ICaseCompareComponent clickOkButton();
    ICaseCompareComponent clickOnFollowUpReceivedNotification();
    ICaseCompareComponent openCaseComparison();
    ICaseCompareComponent expandAllSections();
    ICaseCompareComponent verifyNoDataAvailableColorCC();
    ICaseCompareComponent clickOnCreateFollowUp();
    ICaseCompareComponent clickOnFollowUpPopUpOk();
}
