package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyIntakeComponentsFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public VerifyIntakeComponentsFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.verifyCaseOverviewComponentDisplayed(true);
        page.verifyInitialFollowUpComponentDisplayed(true);
        page.verifyNarrativeCommentsComponentDisplayed(true);
        page.verifyEventProductAssessmentsComponentDisplayed(true);
        page.verifyProductsComponentDisplayed(true);
        page.verifyStudyComponentDisplayed(true);
        page.verifyEventsComponentDisplayed(true);
        page.verifyReporterComponentDisplayed(true);
        page.verifyPatientComponentDisplayed(true);
        page.verifyParentComponentDisplayed(true);
        page.verifyLiteratureComponentDisplayed(true);
        page.verifyReferencesComponentDisplayed(true);
    }
}