package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.picklists.HoldJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IHoldJustificationIntakeOverlay;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import helpers.SOQLHelpers;
import org.apache.commons.lang3.StringUtils;
import utils.LocalizationUtils;
import utils.TestContext;
import utils.wsc.api_query.IntakeQuery;

import java.util.Objects;

import static data.enums.caseintake.ItemStatus.PENDING;
import static org.testng.Assert.assertEquals;

public class VerifyIntakeOnHoldOtherJustificationFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private final String message;
    private final String intakeId;

    public VerifyIntakeOnHoldOtherJustificationFeature(InboxComponentModel model, String message) {
        this.model = model;
        this.message = message;
        this.intakeId = model.getId();
    }

    public VerifyIntakeOnHoldOtherJustificationFeature(String message) {
        this.message = message;
        this.intakeId = TestContext.getIntakeId();
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        } else{
            page = UnifiedPageFactory.getWrappedIntakeItemRecord();
        }
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickOnHold()
                .clickYesButton();
        IHoldJustificationIntakeOverlay holdPopup = CaseIntakePageFactory.getWrappedHoldJustificationOverlay()
                .selectReason(HoldJustificationSnowflake.OTHER);
        holdPopup.save();
        holdPopup.verifyOtherJustificationError();
        holdPopup.typeOtherJustification(message)
                .save()
                .verifyOnHoldToasterMessage(LocalizationUtils.translate(UIStrings.RECORD_SAVED_SUCCESSFULLY));

        page.recordPageHeader().verifyIntakeStatus(PENDING);
        page.recordPageHeader().verifyReleaseHoldBtnDisplayed(true);
        String dataBaseJustification = APIPageFactory.getIntakeQuery().getJustificationByIntakeId(intakeId, TestContext.getAppUser());
        assertEquals(dataBaseJustification, StringUtils.substring(message, 0, 100), "Message has wrong count of character!");
    }
}