package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class FillCaseOverviewComponentFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final CaseComponentModel caseOverviewModel;
    private IIntakeItemRecordPage page;
    private ICaseOverviewComponent caseOverview;


    public FillCaseOverviewComponentFeature(InboxComponentModel model, CaseComponentModel caseOverviewModel) {
        this.model = model;
        this.caseOverviewModel = caseOverviewModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        caseOverview = page.getCaseOverviewComponent().edit();
        waitForHTML();
        fillCaseOverview();
        page.getCaseOverviewComponent().save();
        waitForHTML();
    }

    private void fillCaseOverview() {
        if (Objects.nonNull(caseOverviewModel.getCaseValidity()))
            caseOverview.selectCaseValidity(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getInvalidJustification()))
            caseOverview.fillInvalidJustificationReason(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getInvalidCaseDescription()))
            caseOverview.fillInvalidCaseDescription(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getLocalReceiptDate()))
            caseOverview.fillLocalReceiptDate(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCentralReceiptDate()))
            caseOverview.fillCentralReceiptDate(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCountryOfIncidence()))
            caseOverview.fillCountryOfIncidence(caseOverviewModel.getCountryOfIncidence());
        if (Objects.nonNull(caseOverviewModel.getCaseType()))
            caseOverview.chooseCaseType(caseOverviewModel.getCaseType().getLabelLocalized());
        if (Objects.nonNull(caseOverviewModel.getCaseCategory()))
            caseOverview.chooseCaseCategory(caseOverviewModel.getCaseCategory());
        if (Objects.nonNull(caseOverviewModel.getIsOverrideSeriousnessChecked()))
            caseOverview.checkOverrideCaseSeriousness(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getIsMedicallySignificant()))
            caseOverview.checkMedicallySignificant(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCaseSeriousnessJustification()))
            caseOverview.fillJustificationForOverridingCaseSeriousness(caseOverviewModel.getCaseSeriousnessJustification());
    }
}