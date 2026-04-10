package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.CaseCategorySnowflake;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

import static data.datasets.CaseCategorySetProvider.getLiteratureDisplayedCaseCategories;
import static data.datasets.CaseCategorySetProvider.getLiteratureNotDisplayedCaseCategories;


public class VerifyLiteratureComponentDisplayedFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public VerifyLiteratureComponentDisplayedFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getCaseOverviewComponent().edit();
        verifyLiteratureDisplayed(getLiteratureDisplayedCaseCategories(), true);
        verifyLiteratureDisplayed(getLiteratureNotDisplayedCaseCategories(), false);
    }

    private void verifyLiteratureDisplayed(List<CaseCategorySnowflake> models, boolean isDisplayed) {
        models.forEach(model -> {
            CaseIntakePageFactory.getWrappedIntakeItemRecord()
                    .getCaseOverviewComponent()
                    .chooseCaseCategory(model);
            page.verifyLiteratureComponentDisplayed(isDisplayed);
        });
    }
}