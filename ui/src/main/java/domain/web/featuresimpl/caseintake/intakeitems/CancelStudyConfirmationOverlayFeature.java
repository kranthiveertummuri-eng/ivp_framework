package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;

public class CancelStudyConfirmationOverlayFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final CaseComponentModel caseOverviewModel;
    private IIntakeItemRecordPage page;

    public CancelStudyConfirmationOverlayFeature(InboxComponentModel model, CaseComponentModel caseOverviewModel) {
        this.model = model;
        this.caseOverviewModel = caseOverviewModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getCaseOverviewComponent()
                .edit()
                .chooseCaseCategory(caseOverviewModel.getCaseCategory());
        page.getStudyConfirmationOverlay()
                .verifyConfirmationDisplayed()
                .cancel()
                .cancel()
                .verifyStudyComponentDisplayed(true);
    }
}