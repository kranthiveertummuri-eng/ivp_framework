package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class EditCPCaseComponentFeature extends CaseItemRecordBasePage implements Feature {

    private IIntakeItemRecordPage page;
    private InboxComponentModel model;
    private CaseComponentModel caseModel;
    private ICaseOverviewComponent caseOverview;


    public EditCPCaseComponentFeature(InboxComponentModel model, CaseComponentModel caseModel) {
        this.model = model;
        this.caseModel = caseModel;
    }

    @Override
    public void init() {
        page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
    }

    @Override
    public void execute() {
        caseOverview = page.getCaseOverviewComponent().edit();
        waitForHTML();
        fillCaseOverview();
        page.getCaseOverviewComponent().save();
    }

    private void fillCaseOverview() {
        if (Objects.nonNull(caseModel.getCaseArchive()))
            caseOverview.selectCaseArchive(caseModel.getCaseArchive());
        if (Objects.nonNull(caseModel.getCaseArchiveJustificationOther()))
            caseOverview.fillCaseArchiveJustificationOther(caseModel.getCaseArchiveJustificationOther());
        if (Objects.nonNull(caseModel.getAggregateReportingCaseType()))
            caseOverview.selectAggregateReportingValue(caseModel.getAggregateReportingCaseType());
    }
}