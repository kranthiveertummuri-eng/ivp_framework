package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.picklists.InboxValidReason;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.IJustificationWarningOverlay;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.overlays.caseintake.IMarkAsValidOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static data.enums.caseintake.ItemStatus.INVALID;
import static data.enums.caseintake.ItemStatus.IN_PROGRESS;
import static utils.JavaScriptFunction.waitForHTML;

public class MarkIntakeValidFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private final InboxValidReason validReason;
    private String invalidReason;
    private IIntakeItemRecordPage page;
    IGlobalHeader globalHeader;

    public MarkIntakeValidFeature(InboxComponentModel model) {
        this.model = model;
        this.globalHeader = new GlobalHeader();
        this.validReason = InboxValidReason.ADDITIONAL_INFORMATION_RECEIVED;
    }

    public MarkIntakeValidFeature(InboxValidReason validReason) {
        this.globalHeader = new GlobalHeader();
        this.validReason = validReason;
    }

    public MarkIntakeValidFeature(InboxComponentModel model, InboxValidReason validReason, String invalidReason) {
        this.model = model;
        this.globalHeader = new GlobalHeader();
        this.validReason = validReason;
        this.invalidReason = invalidReason;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedIntakeItemRecord();
        if (Objects.nonNull(model)) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        String validOtherReason = RandomStringUtils.randomAlphabetic(10);
        IMarkAsValidOverlay markAsValidOverlay = CaseIntakePageFactory.getWrappedMarkAsValidOverlay();
        IJustificationWarningOverlay warningOverlay = page.recordPageHeader()
                .markRecordAsValid()
                .verifyWarningMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE);
        if (invalidReason != null) {
            warningOverlay.verifyJustificationValue(invalidReason);
        }
        warningOverlay.clickNoButton()
                .recordPageHeader()
                .verifyIntakeStatus(INVALID)
                .markRecordAsValid()
                .verifyWarningMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE)
                .clickYesButton();
        if (validReason.equals(InboxValidReason.OTHER)) {
            markAsValidOverlay.verifyValidReasons(getValidReasons())
                    .selectReason(validReason)
                    .fillValidReasonCommentAndVerify(validOtherReason)
                    .save();
        } else {
            markAsValidOverlay.verifyValidReasons(getValidReasons())
                    .selectReason(validReason)
                    .save();
        }

        page.verifyToasterMessage("The record has been updated successfully");
        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .verifyPopupNotDisplayed();
        waitForHTML();
        page.recordPageHeader()
                .verifyIntakeStatus(IN_PROGRESS)
                .verifyMarkAsValidBtnDisplayed(false);
    }

    private List<InboxValidReason> getValidReasons() {
        return Arrays.asList(InboxValidReason.values());
    }
}
