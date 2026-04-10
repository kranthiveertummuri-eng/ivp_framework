package domain.web.pageobjects.components.caseintake;

import data.enums.caseintake.SourceGroup;
import domain.web.pageobjects.overlays.caseintake.IDeleteSourceGroupOverlay;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidSDOverlay;
import domain.web.pageobjects.overlays.caseintake.ISourceGroupCommentOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.recognizeformpage.IRecognizeFormPage;
import org.openqa.selenium.Point;

public interface ISourceGroupsComponent<T> {
    IRecognizeFormPage openRecognizeForm();

    ISourceGroupsComponent<T> addNewGroup();

    ISourceGroupsComponent<T> verifyDeleteGroupBtnEnabled(SourceGroup sourceGroup, boolean isEnabled);

    ISourceGroupsComponent<T> verifyAcceptBtnEnabled(SourceGroup sourceGroup, boolean isEnabled);

    ISourceGroupsComponent<T> verifyAcceptAllBtnEnabled(boolean isEnabled);

    ISourceGroupsComponent<T> verifyIsAddNewGroupExist(boolean state);

    ISourceGroupsComponent<T> expandSourceGroup(SourceGroup group);

    ISourceGroupsComponent<T> addFile();

    ISourceGroupsComponent<T> save();

    ISourceGroupsComponent<T> acceptAll();

    IIntakeItemRecordPage openIntakeItem();

    ISourceGroupsComponent<T> accept(SourceGroup group);

    ISourceGroupsComponent<T> verifyDocumentPresentInSourceGroup(SourceGroup group, String document, boolean isPresent);

    ISourceGroupsComponent<T> verifyGroupColorGreen(SourceGroup group);
    boolean isSourceGroupAccepted(SourceGroup group);

    ISourceGroupsComponent<T> dragAndDropDocument(SourceGroup group, String document, SourceGroup targetGroup);

    ISourceGroupsComponent<T> verifyDocumentNotPresentInDropdown(SourceGroup group, String document);

    ISourceGroupsComponent<T> verifyMarkAsInvalidIconsEnabled(boolean isEnabled);

    ISourceGroupsComponent<T> verifySourceGroupColumnDisplayed(SourceGroup sourceGroup, String column, boolean isDisplayed);

    ISourceGroupsComponent<T> verifySourceGroupIsEmpty(SourceGroup group);

    ISourceGroupsComponent<T> addFile(SourceGroup group);

    ISourceGroupsComponent<T> openDropdown(SourceGroup group);

    ISourceGroupsComponent<T> addAllUngrouped(SourceGroup group);

    ISourceGroupsComponent<T> verifyDocumentNotDraggable(SourceGroup group, String document);

    ISourceGroupsComponent<T> ungroupSD(SourceGroup group, String document);

    ISourceGroupsComponent<T> verifyInvalidReason(String document, String invalidReason);

    int getSourceGroupNumber();

    ISourceGroupsComponent<T> selectDocumentFromDropdown(SourceGroup group, String document);

    IDeleteSourceGroupOverlay deleteGroup(SourceGroup group);

    IDeleteSourceGroupOverlay verifyGroupExist(SourceGroup group, boolean isExisted);

    ISourceGroupCommentOverlay clickAddCommentsToGroupButton(SourceGroup group);

    ISourceGroupCommentOverlay clickEditCommentButton(SourceGroup group);

    ISourceGroupsComponent<T> verifyComment(SourceGroup group, String comment);

    boolean isCommentAdded(SourceGroup group);

    ISourceGroupCommentOverlay clickViewCommentButton(SourceGroup group);

    IMarkAsInvalidSDOverlay markDocumentAsInvalid(String document);

    ISourceGroupsComponent<T> verifyIsGroupExpanded();

    void markAllDocumentsAsInvalid(String invalidReason);
    ISourceGroupsComponent<T> selectMultipleDocumentsFromDropdown(SourceGroup group, int noOfItems);
    ISourceGroupsComponent<T> selectDocumentFromMultiSelectDropdown(SourceGroup group, String documentName);
    ISourceGroupsComponent<T> selectFirstDocumentFromDropdown(SourceGroup group);
    ISourceGroupsComponent<T> verifyErrorMessage(String message);
    ISourceGroupsComponent<T> verifyFileExists(SourceGroup group, String document, boolean isExisted);

    Point getComponentPosition();

    void verifyComponentIsBelowPoint(Point point);

    IInboxItemsPage clickOnAcceptAllGroupButton();

    ISourceGroupsComponent<T> verifySourceGroupsComponentPresent(boolean isPresent);
    ISourceGroupsComponent<T> verifyIntakeCount(int count);
}
