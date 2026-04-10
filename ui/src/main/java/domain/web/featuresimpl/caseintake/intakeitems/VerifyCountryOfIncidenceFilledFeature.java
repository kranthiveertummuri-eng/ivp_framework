package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;

public class VerifyCountryOfIncidenceFilledFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private CaseComponentModel caseOverviewModel;

    public VerifyCountryOfIncidenceFilledFeature(InboxComponentModel model, CaseComponentModel caseOverviewModel) {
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
                .verifyCountryOfIncidenceFilled(caseOverviewModel.getCountryOfIncidence())
                .save();
    }
}