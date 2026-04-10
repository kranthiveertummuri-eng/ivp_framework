package domain.web.featuresimpl.caseintake.inboxrecord;

import data.picklists.InboxInvalidReason;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.Arrays;
import java.util.List;

import static data.enums.caseintake.ItemStatus.INVALID;
import static utils.EnumUtil.getRandomEnumExclude;

public class MarkInboxInvalidFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private InboxInvalidReason inboxInvalidReason;

    public MarkInboxInvalidFeature(InboxComponentModel model) {
        this.model = model;
    }

    public MarkInboxInvalidFeature(InboxComponentModel model, InboxInvalidReason inboxInvalidReason) {
        this.model = model;
        this.inboxInvalidReason = inboxInvalidReason;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        IMarkAsInvalidOverlay markAsInvalidOverlay = CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
        page.recordPageHeader()
                .markRecordAsInvalid();
        verifyMarkAsInvalidPopup();
        markAsInvalidOverlay.verifyInvalidReasons(getInvalidReasons());
        if (inboxInvalidReason == null) {
            markAsInvalidOverlay.selectReason(getRandomEnumExclude(InboxInvalidReason.class, InboxInvalidReason.OTHER));
        } else {
            markAsInvalidOverlay.selectReason(inboxInvalidReason);
        }
        markAsInvalidOverlay.save();
        page.verifyToasterMessage(String.format("Inbox Item %s was saved", model.getInboxItem()));
        page.verifyPopupNotDisplayed()
                .recordPageHeader()
                .verifyInboxStatus(INVALID)
                .clickOnInboxStatus();
        markAsInvalidOverlay.verifyInvalidJustificationText(inboxInvalidReason.getName()).clickOnOKButton();
    }
    private void verifyMarkAsInvalidPopup() {
        CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay()
                .verifyPopupOpen()
                .verifyInvalidReasonDisplayed()
                .verifyCancelBtnDisplayed()
                .verifySaveBtnDisplayed();
    }
    private List<InboxInvalidReason> getInvalidReasons() {
        return Arrays.asList(InboxInvalidReason.values());
    }
}