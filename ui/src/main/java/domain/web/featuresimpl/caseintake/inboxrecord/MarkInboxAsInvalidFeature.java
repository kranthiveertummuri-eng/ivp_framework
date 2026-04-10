package domain.web.featuresimpl.caseintake.inboxrecord;

import data.constans.UIStrings;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidInboxOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.util.Arrays;
import java.util.List;

import static data.enums.caseintake.ItemStatus.INVALID;
import static utils.EnumUtil.getRandomEnumExclude;

public class MarkInboxAsInvalidFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private InboxInvalidReason inboxInvalidReason;

    public MarkInboxAsInvalidFeature(InboxComponentModel model) {
        this.model = model;
    }

    public MarkInboxAsInvalidFeature(InboxComponentModel model, InboxInvalidReason inboxInvalidReason) {
        this.model = model;
        this.inboxInvalidReason = inboxInvalidReason;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        IMarkAsInvalidInboxOverlay markAsInvalidOverlay = CaseIntakePageFactory.getWrappedMarkAsInvalidInboxOverlay();
        ItemStatus initialInboxStatus = page.recordPageHeader().getInboxStatus();
        page.recordPageHeader()
                .markRecordAsInvalid();
        verifyMarkAsInvalidPopup();
        markAsInvalidOverlay.clickCancel()
                .recordPageHeader()
                .verifyInboxStatus(initialInboxStatus)
                .markRecordAsInvalid();
        verifyMarkAsInvalidPopup();
        markAsInvalidOverlay.clickSave();
        markAsInvalidOverlay.verifyPopupOpen()
                .verifyInvalidJustificationError(UIStrings.YOU_NEED_REASON_FOR_MARKING_RECORD_INVALID);
        page.recordPageHeader()
                .verifyInboxStatus(initialInboxStatus);
        markAsInvalidOverlay.verifyInvalidReasons(getInvalidReasons());
        if (inboxInvalidReason == null) {
            markAsInvalidOverlay.selectReason(getRandomEnumExclude(InboxInvalidReason.class, InboxInvalidReason.OTHER));
        } else {
            markAsInvalidOverlay.selectReason(inboxInvalidReason);
        }
        markAsInvalidOverlay.clickSave();
        page.verifyToasterMessage(String.format("Inbox Item %s was saved", model.getInboxItem()));
        page.verifyPopupNotDisplayed()
                .recordPageHeader()
                .verifyInboxStatus(INVALID);
    }

    private List<InboxInvalidReason> getInvalidReasons() {
        return Arrays.asList(InboxInvalidReason.values());
    }

    private void verifyMarkAsInvalidPopup() {
        CaseIntakePageFactory.getWrappedMarkAsInvalidInboxOverlay()
                .verifyPopupOpen()
                .verifyInvalidReasonDisplayed()
                .verifyCancelBtnDisplayed()
                .verifySaveBtnDisplayed();
    }
}