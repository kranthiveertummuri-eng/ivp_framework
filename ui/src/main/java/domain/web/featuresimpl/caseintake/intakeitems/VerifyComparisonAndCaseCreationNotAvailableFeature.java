package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyComparisonAndCaseCreationNotAvailableFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public VerifyComparisonAndCaseCreationNotAvailableFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        String error = String.format("You can not perform this action while the Intake Item has \"%s\" Status", model.getItemStatus().getLabel());
        page.getCaseOverviewComponent()
                .clickOnDuplicateSearch()
                .isDuplicateSearchComponentDisplayed()
                .clickSearchBtn()
                .createNewCase();
        page.verifyToasterMessage(error);
        page.closeToaster();
        page.getPotentialDuplicatesComponent()
                .isPotentialDuplicatesComponentDisplayed(true)
                .compare();
        page.verifyToasterMessage(error);
    }
}
