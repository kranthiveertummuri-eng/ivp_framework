package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.ICreateNewCaseOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class CreateNewCaseFromDuplicateSearch extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public CreateNewCaseFromDuplicateSearch(InboxComponentModel model) {
        this.model = model;

    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        ICreateNewCaseOverlay createNewCaseOverlay = page.getCaseOverviewComponent()
                .clickOnDuplicateSearch()
                .isDuplicateSearchComponentDisplayed()
                .clickSearchBtn()
                .createNewCase();

        createNewCaseOverlay.isPopupOpen()
                .verifyYesBtnDisplayed()
                .isNoBtnDisplayed()
                .clickNo();

        page.getDuplicateSearchComponent().isDuplicateSearchComponentDisplayed()
                .createNewCase()
                .clickYes();

        if (createNewCaseOverlay.isProceedAnyWayBtnDisplayed()) {
            createNewCaseOverlay.proceedAnyway();
        }

        page.recordPageHeader().verifyCaseCreationStatus();
        // Commenting the below line because case fill up is taken by promethium as per new BR change
        //page.recordPageHeader().verifyCaseNumberFilled();
    }
}