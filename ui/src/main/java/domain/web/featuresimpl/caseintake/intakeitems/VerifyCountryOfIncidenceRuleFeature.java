package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import data.dto.CaseErrorWarningDto;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;

public class VerifyCountryOfIncidenceRuleFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final CaseErrorWarningDto caseErrorModel;
    private IIntakeItemRecordPage page;
    private CaseComponentModel caseOverviewModel;
    private boolean isErrorDisplayed;


    public VerifyCountryOfIncidenceRuleFeature(InboxComponentModel model, CaseErrorWarningDto caseErrorModel,
                                               CaseComponentModel caseOverviewModel, boolean isErrorDisplayed) {
        this.model = model;
        this.caseErrorModel = caseErrorModel;
        this.isErrorDisplayed = isErrorDisplayed;
        this.caseOverviewModel = caseOverviewModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        new IntakeItemRecordPage().getCaseOverviewComponent()
                .verifyCOIErrorMessageDisplayed(isErrorDisplayed, caseOverviewModel.getCountryOfIncidence().getLabelLocalized());
        new CaseErrorTableFeature(caseErrorModel).verifyCaseErrorIsDisplayed(isErrorDisplayed);
    }
}