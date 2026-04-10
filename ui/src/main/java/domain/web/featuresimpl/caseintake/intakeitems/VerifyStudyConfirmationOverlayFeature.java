package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.datasets.CaseCategorySetProvider.getStudyNotDisplayedCaseCategories;
import static utils.RandomUtil.getRandomSubList;

public class VerifyStudyConfirmationOverlayFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public VerifyStudyConfirmationOverlayFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        getRandomSubList(getStudyNotDisplayedCaseCategories(), 3).forEach(category -> {
            createStudyRecord();
            page.getCaseOverviewComponent()
                    .edit()
                    .chooseCaseCategory(category);
            page.getStudyConfirmationOverlay()
                    .verifyConfirmationDisplayed()
                    .yes();
            page.verifyStudyComponentDisplayed(false);
            page.getCaseOverviewComponent().cancel();
        });
    }

    private void createStudyRecord() {
        page.getStudyComponent()
                .openStudyOverlay()
                .fillProtocolId("ID")
                .save();
    }
}