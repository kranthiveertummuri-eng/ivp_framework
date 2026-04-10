package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyPotentialDuplicatesNotFoundFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public VerifyPotentialDuplicatesNotFoundFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getCaseOverviewComponent()
                .clickOnDuplicateSearch()
                .isDuplicateSearchComponentDisplayed()
                .clickSearchBtn();
        page.getPotentialDuplicatesComponent()
                .verifyDuplicatesNotFoundMessageDisplayed();
    }
}