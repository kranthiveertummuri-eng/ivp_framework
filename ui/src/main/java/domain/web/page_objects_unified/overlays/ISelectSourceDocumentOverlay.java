package domain.web.page_objects_unified.overlays;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.util.List;

public interface ISelectSourceDocumentOverlay {

    ISelectSourceDocumentOverlay selectFile(String name);

    ISelectSourceDocumentOverlay verifyNoDocumentAvailableForProcessing();

    ISelectSourceDocumentOverlay selectFileForTranslation(String name);

    IInboxItemRecordPage clickSendForProcessing();

    ISelectSourceDocumentOverlay verifyTableColumns(List<String> columnList);

    ISelectSourceDocumentOverlay verifySelectSDTableColumns(List<String> columnList);

    IInboxItemRecordPage clickCancelButton();

    ISelectSourceDocumentOverlay verifyTableRowsCount(int rows);

    ISelectSourceDocumentOverlay verifyIsFilePresent(String fileName, boolean isPresent);
}
