package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.picklists.HoldJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IHoldJustificationIntakeOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.EnumUtil;
import utils.LocalizationUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static data.constans.UIStrings.RECORD_SAVED_SUCCESSFULLY;
import static data.enums.caseintake.ItemStatus.PENDING;

public class PutIntakeOnHoldFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private HoldJustificationSnowflake holdJustification;

    public PutIntakeOnHoldFeature(InboxComponentModel model) {
        this.model = model;
    }

    public PutIntakeOnHoldFeature() {
    }

    public PutIntakeOnHoldFeature(HoldJustificationSnowflake holdJustification) {
        this.holdJustification = holdJustification;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickOnHold()
                .verifyWarningMessage(LocalizationUtils.translate(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE))
                .clickYesButton();
        IHoldJustificationIntakeOverlay holdPopup = CaseIntakePageFactory.getWrappedHoldJustificationOverlay()
                .verifyJustificationReasons(getJustificationReasons());
        holdPopup.save();
        holdPopup.verifyErrorMessageDisplayed()
                .selectReason(
                        Objects.isNull(holdJustification) ?
                                EnumUtil.getRandomEnumExclude(HoldJustificationSnowflake.class, HoldJustificationSnowflake.OTHER) : holdJustification)
                .save()
                .verifyOnHoldToasterMessage(LocalizationUtils.translate(RECORD_SAVED_SUCCESSFULLY));

        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .verifyIntakeStatus(PENDING)
                .verifyReleaseHoldBtnDisplayed(true);
    }

    private List<HoldJustificationSnowflake> getJustificationReasons() {
        return Arrays.asList(HoldJustificationSnowflake.values());
    }
}