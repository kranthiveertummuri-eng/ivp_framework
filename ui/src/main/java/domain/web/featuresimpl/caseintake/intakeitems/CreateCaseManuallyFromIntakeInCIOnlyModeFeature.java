package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.page_objects_unified.overlays.ICreateNewCaseOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import utils.TimeUtils;

import static data.enums.caseintake.ItemStatus.PENDING_AS_INITIAL;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CreateCaseManuallyFromIntakeInCIOnlyModeFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public CreateCaseManuallyFromIntakeInCIOnlyModeFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        ICreateNewCaseOverlay createNewCaseOverlay = page.recordPageHeader().createNewCase();

        createNewCaseOverlay.isPopupOpen()
                .verifyYesBtnDisplayed()
                .isNoBtnDisplayed()
                .clickYes();

        if (createNewCaseOverlay.isProceedAnyWayBtnDisplayed()) {
            createNewCaseOverlay.proceedAnyway();
        }
        TimeUtils.tryWaitUntil(() -> {
            UnifiedPageFactory.getWrappedGlobalHeader().refreshActiveTab();
            waitForHTML();
            waitForSpinnerToDisappear();
            return PENDING_AS_INITIAL.getLabel().equals(page.recordPageHeader().getIntakeStatus().getLabel());
        }, TimeUtils.TIMEOUT_XXXL);
    }
}