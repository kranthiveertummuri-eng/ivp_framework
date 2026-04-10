package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.List;

import static data.enums.caseintake.SDTableColumns.ADD_TO_ALL_GROUPS;
import static data.enums.caseintake.SDTableColumns.SEND_FOR_PROCESSING;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class VerifyAffiliateIntakeInboxFunctionalityFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SDTableFeature sdTableFeature;
    private IInboxItemRecordPage page;

    public VerifyAffiliateIntakeInboxFunctionalityFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdTableFeature = new SDTableFeature(sdDto);
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .verifyIsMarkAsInvalidButtonDisplayed(true)
                .inboxItemRecordPage()
                .getSourceDocumentsComponent()
                .verifyAffiliateCompleteButtonEnabled(true)
                .verifyRedactButtonEnabled(false)
                .verifyUploadButtonEnabled(true)
                .verifyDocumentProcessingButtonExist(false);
        sdTableFeature.verifySelectForPreviewingCheckboxEnabled(true);
        sdTableFeature.verifyProtectedToggleEnabled(true);
        sdTableFeature.verifyIsRedactedCheckboxEnabled(false);
//        sdTableFeature.verifyIsTranslationRequiredCheckboxEnabled(false);
        sdTableFeature.verifySDTableColumnsMissing(List.of(ADD_TO_ALL_GROUPS.getColumn(), SEND_FOR_PROCESSING.getColumn()));
        sdTableFeature.verifyMarkAsInvalidButtonEnabled(false);
        sdTableFeature.verifyReprocessButtonEnabled(false);
        page.getBoxPreviewerComponent().verifyBoxPreviewerComponentDisplayed(true)
                .verifyOpenInNewWindowButtonEnabled(true);
        sdTableFeature.clickOnProtectedToggle();
        waitForSpinnerToDisappear();
        sdTableFeature.verifyProtectedToggleSwitchedOn(false);
        page.getSourceDocumentsComponent().verifyRedactButtonEnabled(true);
        sdTableFeature.verifyIsRedactedCheckboxEnabled(true);
//        sdTableFeature.verifyIsTranslationRequiredCheckboxEnabled(true);
        sdTableFeature.verifyMarkAsInvalidButtonEnabled(true);

    }
}
