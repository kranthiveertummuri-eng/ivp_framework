package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.CaseCategorySnowflake;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

import static data.datasets.CaseCategorySetProvider.getStudyDisplayedCaseCategories;
import static data.datasets.CaseCategorySetProvider.getStudyNotDisplayedCaseCategories;


public class VerifyStudyComponentDisplayedFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public VerifyStudyComponentDisplayedFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getCaseOverviewComponent().edit();
        verifyStudyDisplayed(getStudyDisplayedCaseCategories(), true);
        verifyStudyDisplayed(getStudyNotDisplayedCaseCategories(), false);
    }

    private void verifyStudyDisplayed(List<CaseCategorySnowflake> models, boolean isDisplayed) {
        models.forEach(model -> {
            CaseIntakePageFactory.getWrappedIntakeItemRecord()
                    .getCaseOverviewComponent()
                    .chooseCaseCategory(model);
            page.verifyStudyComponentDisplayed(isDisplayed);
        });
    }
}