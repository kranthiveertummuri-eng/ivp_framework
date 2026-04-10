package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.datasets.CaseCategorySetProvider.getLiteratureNotDisplayedCaseCategories;
import static utils.RandomUtil.getRandomSubList;


public class VerifyLiteratureConfirmationOverlayFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public VerifyLiteratureConfirmationOverlayFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        getRandomSubList(getLiteratureNotDisplayedCaseCategories(), 3).forEach(category -> {
            createLiteratureRecord();
            page.getCaseOverviewComponent()
                    .edit()
                    .chooseCaseCategory(category);
            page.getLiteratureConfirmationOverlay()
                    .verifyConfirmationDisplayed()
                    .yes();
            page.verifyLiteratureComponentDisplayed(false);
            page.getCaseOverviewComponent()
                    .cancel();
        });
    }

    private void createLiteratureRecord() {
        page.getLiteratureComponent()
                .openLiteratureOverlay()
                .fillAuthor("Pablo Picasso")
                .save();
    }
}