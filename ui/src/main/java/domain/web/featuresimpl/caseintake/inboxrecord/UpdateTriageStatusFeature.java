package domain.web.featuresimpl.caseintake.inboxrecord;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDocumentViewerPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IiTriageOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class UpdateTriageStatusFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private SDTableFeature sdTableFeature;
    private SDTableFeature sdTableFeatureAfterTriage;
    private IInboxItemRecordPage page;
    private boolean isTriageAccept;
    private SDDto sdDtoBefore;
    private SDDto sdDtoAfter;


    public UpdateTriageStatusFeature(InboxComponentModel model, SDDto sdDtoBefore, SDDto sdDtoAfter, boolean isTriageAccept) {
        this.model = model;
        this.isTriageAccept=isTriageAccept;
        this.sdDtoBefore = sdDtoBefore;
        this.sdDtoAfter = sdDtoAfter;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.TRIAGE, model);
    }

    @Override
    public void execute() {
        Selenide.refresh();
        IDocumentViewerPage iDocumentViewerPage = page.getSourceDocumentsComponent().openDocumentForTriage(sdDtoBefore.getFileName());
        iDocumentViewerPage.verifyDocumentValidity(true);
        if (isTriageAccept) {
            iDocumentViewerPage.clickTriageAccept();
            triageAccept();
            waitForHTML();
            page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
        } else {
            iDocumentViewerPage.clickTriageReject();
            triageReject();
            waitForHTML();
        }
    }

    private void triageAccept() {
        IiTriageOverlay iTriageOverlay = CaseIntakePageFactory.getItriageOverlay();
        waitForHTML();
        iTriageOverlay.verifyPopupOpen().clickYesButton().selectReason("Other");
        iTriageOverlay.save();
        iTriageOverlay.verifyWarningMessage();
        iTriageOverlay.acceptJustificationComment("Accept")
                    .verifyCancelBtnVisible()
                    .save();
        waitForSpinnerToDisappear();
    }
    private void triageReject() {
        IiTriageOverlay iTriageOverlay = CaseIntakePageFactory.getItriageOverlay();
        waitForHTML();
        iTriageOverlay.verifyPopupOpen().clickYesButton().selectReason("Other");
        iTriageOverlay.save();
        iTriageOverlay.verifyWarningMessage();
        iTriageOverlay.rejectJustificationComment("Reject")
                .verifyCancelBtnVisible()
                .save();
        waitForSpinnerToDisappear();
    }
}
