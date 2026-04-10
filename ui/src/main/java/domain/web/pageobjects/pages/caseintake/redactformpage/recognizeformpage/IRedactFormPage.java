package domain.web.pageobjects.pages.caseintake.redactformpage.recognizeformpage;

import domain.web.page_objects_unified.pages.IDocumentViewerPage;
import domain.web.pageobjects.overlays.caseintake.IRedactOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface IRedactFormPage {

    IRedactFormPage verifyRedactionFormOpened();

    IRedactFormPage redactCanvas();

    IRedactOverlay clickRedactButton();

    IRedactFormPage switchToFrame();

    IDocumentViewerPage switchOutOfFrame();
}
